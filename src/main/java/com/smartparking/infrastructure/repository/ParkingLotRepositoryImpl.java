package com.smartparking.infrastructure.repository;

import com.smartparking.domain.model.ParkingLevel;
import com.smartparking.domain.model.ParkingLot;
import com.smartparking.domain.model.ParkingSlot;
import com.smartparking.domain.repository.ParkingLotRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ParkingLotRepositoryImpl implements ParkingLotRepository {
    private final ConcurrentMap<Long, ParkingLot> storage = new ConcurrentHashMap<>();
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
        storage.remove(id);
    }

    private ParkingLot deepCopy(ParkingLot original) {
        if (original == null) return null;

        ParkingLot copy = new ParkingLot();
        copy.setId(original.getId());
        copy.setName(original.getName());

        List<ParkingLevel> copiedLevels = new ArrayList<>();
        for (ParkingLevel level : original.getLevels()) {
            ParkingLevel lvlCopy = new ParkingLevel();
            lvlCopy.setId(level.getId());

            List<ParkingSlot> copiedSlots = new ArrayList<>();
            for (ParkingSlot slot : level.getSlots()) {
                ParkingSlot slotCopy = new ParkingSlot();
                slotCopy.setId(slot.getId());
                slotCopy.setSlotType(slot.getSlotType());
                slotCopy.setStatus(slot.getStatus());
                copiedSlots.add(slotCopy);
            }
            lvlCopy.setSlots(copiedSlots);
            copiedLevels.add(lvlCopy);
        }

        copy.setLevels(copiedLevels);

        return copy;
    }
}