package com.smartparking.service;

import com.smartparking.model.enums.VehicleType;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;

public interface SlotAssignmentService {
    ParkingSlot findAvailableSlot(ParkingLot lot, VehicleType vehicleType);
}