package com.smartparking.service.impl;

import com.smartparking.model.ParkingLevel;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.ParkingTicket;
import com.smartparking.model.enums.SlotStatus;
import com.smartparking.model.enums.VehicleType;
import com.smartparking.repository.ParkingLotRepository;
import com.smartparking.repository.ParkingTicketRepository;
import com.smartparking.service.SlotAssignmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CheckInServiceImplTest {
    private ParkingLotRepository lotRepository;
    private ParkingTicketRepository ticketRepository;
    private SlotAssignmentService slotAssignmentService;
    private CheckInServiceImpl service;

    @BeforeEach
    void setup() {
        lotRepository = mock(ParkingLotRepository.class);
        ticketRepository = mock(ParkingTicketRepository.class);
        slotAssignmentService = mock(SlotAssignmentService.class);
        service = new CheckInServiceImpl(lotRepository, ticketRepository, slotAssignmentService);
    }

    @Test
    void checkIn_throwsIfVehicleAlreadyCheckedIn() {
        //Arrange
        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.of(new ParkingTicket()));

        //Act & Assert
        assertThrows(IllegalStateException.class, () ->
                service.checkIn("AA1111", VehicleType.CAR)
        );
    }

    @Test
    void checkIn_throwsIfLotNotFound() {
        //Arrange
        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.empty());

        when(lotRepository.findById(1L))
                .thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                service.checkIn("AA1111", VehicleType.CAR)
        );
    }

    @Test
    void checkIn_throwsIfNoAvailableSlot() {
        //Arrange
        ParkingLot lot = lotWithLevels();
        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.empty());
        when(lotRepository.findById(1L))
                .thenReturn(Optional.of(lot));
        when(slotAssignmentService.findAvailableSlot(lot, VehicleType.CAR))
                .thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                service.checkIn("AA1111", VehicleType.CAR)
        );
    }

    @Test
    void checkIn_successfullyAssignsSlotAndSavesTicket() {
        //Arrange
        ParkingSlot slot = new ParkingSlot();
        slot.setId(100L);
        slot.setStatus(SlotStatus.AVAILABLE);

        ParkingLevel level = new ParkingLevel();
        level.setId(200L);
        level.setSlots(List.of(slot));

        ParkingLot lot = new ParkingLot();
        lot.setId(1L);
        lot.setLevels(List.of(level));

        when(ticketRepository.findActiveByLicense("AA1111"))
                .thenReturn(Optional.empty());

        when(lotRepository.findById(1L))
                .thenReturn(Optional.of(lot));

        when(slotAssignmentService.findAvailableSlot(lot, VehicleType.CAR))
                .thenReturn(Optional.of(slot));

        ParkingTicket savedTicket = new ParkingTicket();
        savedTicket.setId(999L);
        when(ticketRepository.save(any(ParkingTicket.class)))
                .thenReturn(savedTicket);

        //Act
        service.checkIn("AA1111", VehicleType.CAR);

        //Assert
        assertEquals(SlotStatus.OCCUPIED, slot.getStatus());
        verify(lotRepository).save(lot);
        verify(ticketRepository).save(argThat(ticket ->
                ticket.getVehicle().getLicensePlate().equals("AA1111")
                        && ticket.getVehicle().getType() == VehicleType.CAR
                        && ticket.getSlotId() == 100L
                        && ticket.getLevelId() == 200L
        ));
    }

    private ParkingLot lotWithLevels(ParkingLevel... levels) {
        ParkingLot lot = new ParkingLot();
        lot.setLevels(List.of(levels));
        return lot;
    }
}