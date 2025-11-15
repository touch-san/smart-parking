package com.smartparking.infrastructure.mapper;

import com.smartparking.domain.model.ParkingReceipt;
import com.smartparking.domain.model.ParkingTicket;
import com.smartparking.dto.response.ActiveSessionResponse;
import com.smartparking.dto.response.CheckInResponse;
import com.smartparking.dto.response.CheckOutResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ParkingMapper {
    public CheckInResponse toCheckInResponse(ParkingTicket ticket) {
        CheckInResponse dto = new CheckInResponse();
        dto.ticketId = ticket.getId();
        dto.slotId = ticket.getSlotId();
        dto.levelId = ticket.getLevelId();
        dto.entryTime = ticket.getEntryTime();
        return dto;
    }

    public CheckOutResponse toCheckOutResponse(ParkingReceipt receipt) {
        CheckOutResponse dto = new CheckOutResponse();
        dto.licensePlate = receipt.getLicensePlate();
        dto.slotId = receipt.getSlotId();
        dto.levelId = receipt.getLevelId();
        dto.entryTime = receipt.getEntryTime();
        dto.exitTime = receipt.getExitTime();
        dto.fee = receipt.getFee();
        return dto;
    }

    public ActiveSessionResponse toActiveSessionResponse(ParkingTicket ticket) {
        ActiveSessionResponse dto = new ActiveSessionResponse();
        dto.licensePlate = ticket.getLicensePlate();
        dto.slotId = ticket.getSlotId();
        dto.levelId = ticket.getLevelId();
        dto.entryTime = ticket.getEntryTime();
        return dto;
    }

    public List<ActiveSessionResponse> toActiveSessionList(List<ParkingTicket> tickets) {
        return tickets.stream()
                .map(this::toActiveSessionResponse)
                .toList();
    }
}
