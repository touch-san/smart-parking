package com.smartparking.service.impl;

import com.smartparking.model.*;
import com.smartparking.model.enums.SlotStatus;
import com.smartparking.repository.ParkingLotRepository;
import com.smartparking.repository.ParkingTicketRepository;
import com.smartparking.service.CheckOutService;
import com.smartparking.service.FeeCalculationStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class CheckOutServiceImpl implements CheckOutService {

    private final ParkingTicketRepository ticketRepository;
    private final ParkingLotRepository lotRepository;
    private final FeeCalculationStrategy feeStrategy;

    public CheckOutServiceImpl(
            ParkingTicketRepository ticketRepository,
            ParkingLotRepository lotRepository,
            FeeCalculationStrategy feeStrategy
    ) {
        this.ticketRepository = ticketRepository;
        this.lotRepository = lotRepository;
        this.feeStrategy = feeStrategy;
    }

    @Override
    public ParkingReceipt checkOut(String licensePlate) {

        ParkingTicket ticket = ticketRepository.findActiveByLicense(licensePlate)
                .orElseThrow(() -> new IllegalArgumentException("No active session found"));

        LocalDateTime exitTime = LocalDateTime.now();
        ticket.setExitTime(exitTime);

        ParkingLot lot = lotRepository.findById(1L).orElseThrow();
        ParkingLevel level = lot.getLevels()
                .stream()
                .filter(l -> l.getId().equals(ticket.getLevelId()))
                .findFirst()
                .orElseThrow();

        ParkingSlot slot = level.getSlots()
                .stream()
                .filter(s -> s.getId().equals(ticket.getSlotId()))
                .findFirst()
                .orElseThrow();

        slot.setStatus(SlotStatus.AVAILABLE);
        lotRepository.save(lot);
        BigDecimal fee = feeStrategy.calculateFee(ticket, exitTime);

        ParkingReceipt receipt = new ParkingReceipt();
        receipt.setLicensePlate(ticket.getVehicle().getLicensePlate());
        receipt.setSlotId(ticket.getSlotId());
        receipt.setLevelId(ticket.getLevelId());
        receipt.setEntryTime(ticket.getEntryTime());
        receipt.setExitTime(exitTime);
        receipt.setFee(fee);

        ticketRepository.delete(ticket);

        return receipt;
    }
}
