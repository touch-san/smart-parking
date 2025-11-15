package com.smartparking.domain.service;

import com.smartparking.domain.model.ParkingReceipt;

public interface CheckOutService {
    ParkingReceipt checkOut(String license);
}
