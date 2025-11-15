package com.smartparking.domain.model;

import java.time.LocalDateTime;

public class ParkingTicket {
    private Long id;
    private String licensePlate;
    private Long slotId;
    private Long levelId;
    private LocalDateTime entryTime;
}
