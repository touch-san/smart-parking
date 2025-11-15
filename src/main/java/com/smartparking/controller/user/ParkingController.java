package com.smartparking.controller.user;

import com.smartparking.domain.model.ParkingReceipt;
import com.smartparking.domain.model.ParkingTicket;
import com.smartparking.domain.repository.ParkingTicketRepository;
import com.smartparking.domain.service.CheckInService;
import com.smartparking.domain.service.CheckOutService;
import com.smartparking.dto.request.CheckInRequest;
import com.smartparking.dto.request.CheckOutRequest;
import com.smartparking.dto.response.ActiveSessionResponse;
import com.smartparking.dto.response.CheckInResponse;
import com.smartparking.dto.response.CheckOutResponse;
import com.smartparking.infrastructure.mapper.ParkingMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
public class ParkingController {
    private final CheckInService checkInService;
    private final CheckOutService checkOutService;
    private final ParkingTicketRepository ticketRepository;
    private final ParkingMapper mapper;

    public ParkingController(
            CheckInService checkInService,
            CheckOutService checkOutService,
            ParkingTicketRepository ticketRepository,
            ParkingMapper mapper
    ) {
        this.checkInService = checkInService;
        this.checkOutService = checkOutService;
        this.ticketRepository = ticketRepository;
        this.mapper = mapper;
    }


    @PostMapping("/check-in")
    public ResponseEntity<CheckInResponse> checkIn(@RequestBody CheckInRequest request) {
        ParkingTicket ticket = checkInService.checkIn(request.licensePlate, request.vehicleType);
        return ResponseEntity.ok(mapper.toCheckInResponse(ticket));
    }

    @PostMapping("/check-out")
    public ResponseEntity<CheckOutResponse> checkOut(@RequestBody CheckOutRequest request) {
        ParkingReceipt receipt = checkOutService.checkOut(request.licensePlate);
        return ResponseEntity.ok(mapper.toCheckOutResponse(receipt));
    }

    @GetMapping("/active")
    public ResponseEntity<List<ActiveSessionResponse>> activeTickets() {
        List<ParkingTicket> tickets = ticketRepository.findAllActive();
        return ResponseEntity.ok(mapper.toActiveSessionList(tickets));
    }
}
