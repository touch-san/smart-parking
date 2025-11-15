package com.smartparking.controller.user;

import com.smartparking.domain.enums.VehicleType;
import com.smartparking.domain.model.ParkingReceipt;
import com.smartparking.domain.model.ParkingTicket;
import com.smartparking.domain.repository.ParkingTicketRepository;
import com.smartparking.domain.service.CheckInService;
import com.smartparking.domain.service.CheckOutService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
public class ParkingController {
    private final CheckInService checkInService;
    private final CheckOutService checkOutService;
    private final ParkingTicketRepository ticketRepository;

    public ParkingController(
            CheckInService checkInService,
            CheckOutService checkOutService,
            ParkingTicketRepository ticketRepository
    ) {
        this.checkInService = checkInService;
        this.checkOutService = checkOutService;
        this.ticketRepository = ticketRepository;
    }

    @PostMapping("/check-in")
    public ResponseEntity<ParkingTicket> checkIn(
            @RequestParam String licensePlate,
            @RequestParam VehicleType type
    ) {
        ParkingTicket ticket = checkInService.checkIn(licensePlate, type);
        return ResponseEntity.ok(ticket);
    }

    @PostMapping("/check-out")
    public ResponseEntity<ParkingReceipt> checkOut(
            @RequestParam String licensePlate
    ) {
        ParkingReceipt receipt = checkOutService.checkOut(licensePlate);
        return ResponseEntity.ok(receipt);
    }

    @GetMapping("/active")
    public ResponseEntity<List<ParkingTicket>> activeTickets() {
        return ResponseEntity.ok(ticketRepository.findAllActive());
    }
}
