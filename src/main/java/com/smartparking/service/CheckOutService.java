package com.smartparking.service;

import com.smartparking.model.ParkingReceipt;

public interface CheckOutService {
    ParkingReceipt checkOut(String license);
}
