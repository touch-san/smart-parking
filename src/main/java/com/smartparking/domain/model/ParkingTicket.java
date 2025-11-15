package com.smartparking.domain.model;

import com.smartparking.domain.enums.VehicleType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ParkingTicket {
    private Long id;
    private String licensePlate;
    private Long slotId;
    private Long levelId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private VehicleType vehicleType;
}
