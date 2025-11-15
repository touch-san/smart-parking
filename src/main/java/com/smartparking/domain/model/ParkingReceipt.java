package com.smartparking.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class ParkingReceipt {
    private String licensePlate;
    private Long slotId;
    private Long levelId;

    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    private BigDecimal fee;
}
