package com.smartparking.repository.impl;

import com.smartparking.model.ParkingLot;
import com.smartparking.repository.ParkingLotRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import static com.smartparking.model.ParkingLot.deepCopy;

@Repository
public class ParkingLotRepositoryImpl implements ParkingLotRepository {
    private final Map<Long, ParkingLot> storage = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public ParkingLot save(ParkingLot lot) {
        if (lot.getId() == null) {
            lot.setId(idGenerator.getAndIncrement());
        }
        storage.put(lot.getId(), deepCopy(lot));
        return lot;
    }

    @Override
    public Optional<ParkingLot> findById(Long id) {
        ParkingLot lot = storage.get(id);
        return Optional.ofNullable(deepCopy(lot));
    }

    @Override
    public void deleteById(Long id) {
        ParkingLot removed = storage.remove(id);
        if (removed == null) {
            throw new IllegalStateException("No parking lot with id " + id);
        }
    }

}