package com.smartparking.infrastructure.service;

import com.smartparking.domain.enums.SlotStatus;
import com.smartparking.domain.enums.VehicleType;
import com.smartparking.domain.model.ParkingLevel;
import com.smartparking.domain.model.ParkingLot;
import com.smartparking.domain.model.ParkingSlot;
import com.smartparking.domain.model.ParkingTicket;
import com.smartparking.domain.repository.ParkingLotRepository;
import com.smartparking.domain.repository.ParkingTicketRepository;
import com.smartparking.domain.service.CheckInService;
import com.smartparking.domain.service.SlotAssignmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CheckInServiceImpl implements CheckInService {
    private final ParkingLotRepository lotRepository;
    private final ParkingTicketRepository ticketRepository;
    private final SlotAssignmentService slotAssignmentService;

    public CheckInServiceImpl(
            ParkingLotRepository lotRepository,
            ParkingTicketRepository ticketRepository,
            SlotAssignmentService slotAssignmentService
    ) {
        this.lotRepository = lotRepository;
        this.ticketRepository = ticketRepository;
        this.slotAssignmentService = slotAssignmentService;
    }

    @Override
    public ParkingTicket checkIn(String licensePlate, VehicleType vehicleType) {
        ticketRepository.findActiveByLicense(licensePlate)
                .ifPresent(t -> {
                    throw new IllegalStateException("Vehicle already checked in");
                });

        ParkingLot lot = lotRepository.findById(1L)
                .orElseThrow(() -> new IllegalArgumentException("Parking lot not found"));

        ParkingSlot slot = slotAssignmentService.findAvailableSlot(lot, vehicleType);
        if (slot == null) {
            throw new IllegalStateException("No suitable parking slot available");
        }
        slot.setStatus(SlotStatus.OCCUPIED);
        lotRepository.save(lot);

        ParkingTicket ticket = new ParkingTicket();
        ticket.setLicensePlate(licensePlate);
        ticket.setSlotId(slot.getId());
        ticket.setLevelId(findLevelOfSlot(lot, slot.getId()));
        ticket.setEntryTime(LocalDateTime.now());
        ticket.setVehicleType(vehicleType);

        return ticketRepository.save(ticket);
    }

    private Long findLevelOfSlot(ParkingLot lot, Long slotId) {
        return lot.getLevels().stream()
                .filter(l -> l.getSlots().stream().anyMatch(s -> s.getId().equals(slotId)))
                .findFirst()
                .map(ParkingLevel::getId)
                .orElseThrow();
    }
}
