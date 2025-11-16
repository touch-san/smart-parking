package com.smartparking.service.impl;

import com.smartparking.model.*;
import com.smartparking.model.enums.SlotStatus;
import com.smartparking.model.enums.VehicleType;
import com.smartparking.repository.ParkingLotRepository;
import com.smartparking.repository.ParkingTicketRepository;
import com.smartparking.service.FeeCalculationStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class CheckOutServiceImplTest {
    private ParkingTicketRepository ticketRepository;
    private ParkingLotRepository lotRepository;
    private FeeCalculationStrategy feeStrategy;

    private CheckOutServiceImpl service;

    @BeforeEach
    void setup() {
        ticketRepository = mock(ParkingTicketRepository.class);
        lotRepository = mock(ParkingLotRepository.class);
        feeStrategy = mock(FeeCalculationStrategy.class);

        service = new CheckOutServiceImpl(ticketRepository, lotRepository, feeStrategy);
    }

    @Test
    void checkOut_throwsIfNoActiveTicket() {
        //Arrange
        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                service.checkOut("AA1111")
        );
    }

    @Test
    void checkOut_throwsIfLevelMissing() {
        //Arrange
        ParkingTicket ticket = new ParkingTicket();
        ticket.setLevelId(10L);
        ticket.setSlotId(100L);
        ticket.setVehicle(vehicle("AA1111"));

        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.of(ticket));

        ParkingLot lot = new ParkingLot();
        lot.setLevels(List.of());

        when(lotRepository.findById(1L)).thenReturn(Optional.of(lot));

        //Act & Assert
        assertThrows(NoSuchElementException.class, () ->
                service.checkOut("AA1111")
        );
    }

    @Test
    void checkOut_throwsIfSlotMissing() {
        //Arrange
        ParkingTicket ticket = new ParkingTicket();
        ticket.setLevelId(200L);
        ticket.setSlotId(999L);
        ticket.setVehicle(vehicle("AA1111"));

        ParkingLevel level = new ParkingLevel();
        level.setId(200L);
        level.setSlots(List.of());

        ParkingLot lot = new ParkingLot();
        lot.setLevels(List.of(level));

        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.of(ticket));
        when(lotRepository.findById(1L))
                .thenReturn(Optional.of(lot));

        //Act & Assert
        assertThrows(NoSuchElementException.class, () ->
                service.checkOut("AA1111")
        );
    }

    @Test
    void checkOut_success() {
        //Arrange
        ParkingTicket ticket = new ParkingTicket();
        ticket.setSlotId(100L);
        ticket.setLevelId(200L);
        ticket.setEntryTime(LocalDateTime.of(2025, 1, 1, 10, 0));
        ticket.setVehicle(vehicle("AA1111"));

        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.of(ticket));

        ParkingSlot slot = new ParkingSlot();
        slot.setId(100L);
        slot.setStatus(SlotStatus.OCCUPIED);

        ParkingLevel level = new ParkingLevel();
        level.setId(200L);
        level.setSlots(List.of(slot));

        ParkingLot lot = new ParkingLot();
        lot.setLevels(List.of(level));

        when(lotRepository.findById(1L)).thenReturn(Optional.of(lot));

        when(feeStrategy.calculateFee(eq(ticket), any(LocalDateTime.class)))
                .thenReturn(BigDecimal.valueOf(10));

        //Act
        ParkingReceipt receipt = service.checkOut("AA1111");

        //Assert
        assertEquals(SlotStatus.AVAILABLE, slot.getStatus());
        assertEquals("AA1111", receipt.getLicensePlate());
        assertEquals(100L, receipt.getSlotId());
        assertEquals(200L, receipt.getLevelId());
        assertEquals(ticket.getEntryTime(), receipt.getEntryTime());
        assertNotNull(receipt.getExitTime());
        assertEquals(BigDecimal.valueOf(10), receipt.getFee());

        verify(lotRepository).save(lot);
        verify(ticketRepository).delete(ticket);
        verify(feeStrategy).calculateFee(eq(ticket), any(LocalDateTime.class));
    }

    private Vehicle vehicle(String plate) {
        Vehicle v = new Vehicle();
        v.setLicensePlate(plate);
        v.setType(VehicleType.CAR);
        return v;
    }
}