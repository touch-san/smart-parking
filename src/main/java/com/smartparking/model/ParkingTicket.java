package com.smartparking.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ParkingTicket {
    private Long id;
    private Long slotId;
    private Long levelId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Vehicle vehicle;

    public static ParkingTicket deepCopy(ParkingTicket original) {
        if (original == null) return null;

        ParkingTicket copy = new ParkingTicket();
        copy.setId(original.getId());
        copy.setSlotId(original.getSlotId());
        copy.setLevelId(original.getLevelId());
        copy.setEntryTime(original.getEntryTime());
        copy.setExitTime(original.getExitTime());

        Vehicle vehicle = new Vehicle();
        vehicle.setType(original.getVehicle().getType());
        vehicle.setLicensePlate(original.getVehicle().getLicensePlate());
        copy.setVehicle(vehicle);
        return copy;
    }
}
