package com.smartparking.service;

import com.smartparking.model.enums.VehicleType;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;

import java.util.Optional;

public interface SlotAssignmentService {
    Optional<ParkingSlot> findAvailableSlot(ParkingLot lot, VehicleType vehicleType);
}