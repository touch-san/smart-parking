package com.smartparking.repository;

import com.smartparking.model.ParkingLot;

import java.util.Optional;

public interface ParkingLotRepository {
    ParkingLot save(ParkingLot lot);

    Optional<ParkingLot> findById(Long id);

    void deleteById(Long id);
}