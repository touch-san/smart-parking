package com.smartparking.service;

import com.smartparking.model.enums.VehicleType;
import com.smartparking.model.ParkingTicket;

public interface CheckInService {
    ParkingTicket checkIn(String license, VehicleType type);
}
