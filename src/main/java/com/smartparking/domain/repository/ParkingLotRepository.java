package com.smartparking.domain.repository;

import com.smartparking.domain.model.ParkingLot;

import java.util.Optional;

public interface ParkingLotRepository {
    ParkingLot save(ParkingLot lot);

    Optional<ParkingLot> findById(Long id);

    void deleteById(Long id);
}