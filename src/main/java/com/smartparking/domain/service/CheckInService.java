package com.smartparking.domain.service;

import com.smartparking.domain.enums.VehicleType;
import com.smartparking.domain.model.ParkingTicket;

public interface CheckInService {
    ParkingTicket checkIn(String license, VehicleType type);
}
