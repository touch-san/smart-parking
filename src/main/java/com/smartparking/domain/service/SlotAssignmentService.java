package com.smartparking.domain.service;

import com.smartparking.domain.enums.VehicleType;
import com.smartparking.domain.model.ParkingLot;
import com.smartparking.domain.model.ParkingSlot;

public interface SlotAssignmentService {
    ParkingSlot findAvailableSlot(ParkingLot lot, VehicleType vehicleType);
}