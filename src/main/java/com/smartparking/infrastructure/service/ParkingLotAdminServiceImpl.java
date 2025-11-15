package com.smartparking.infrastructure.service;

import com.smartparking.domain.enums.SlotStatus;
import com.smartparking.domain.enums.SlotType;
import com.smartparking.domain.model.ParkingLevel;
import com.smartparking.domain.model.ParkingLot;
import com.smartparking.domain.model.ParkingSlot;
import com.smartparking.domain.repository.ParkingLotRepository;
import com.smartparking.domain.service.admin.ParkingLotAdminService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.UUID;

@Service
public class ParkingLotAdminServiceImpl implements ParkingLotAdminService {

    private final ParkingLotRepository lotRepository;

    public ParkingLotAdminServiceImpl(ParkingLotRepository lotRepository) {
        this.lotRepository = lotRepository;
    }

    @Override
    public ParkingLot createParkingLot(String name) {
        ParkingLot lot = new ParkingLot();
        lot.setName(name);
        lot.setLevels(new ArrayList<>());
        return lotRepository.save(lot);
    }

    @Override
    public void deleteParkingLot(Long lotId) {
        lotRepository.deleteById(lotId);
    }

    @Override
    public ParkingLevel addLevel(Long lotId) {
        ParkingLot lot = getOrThrow(lotId);

        ParkingLevel level = new ParkingLevel();
        level.setId(generateId());
        level.setSlots(new ArrayList<>());

        lot.getLevels().add(level);
        lotRepository.save(lot);

        return level;
    }

    @Override
    public void removeLevel(Long lotId, Long levelId) {
        ParkingLot lot = getOrThrow(lotId);
        lot.getLevels().removeIf(l -> l.getId().equals(levelId));
        lotRepository.save(lot);
    }

    @Override
    public ParkingSlot addSlot(Long lotId, Long levelId, SlotType type) {
        ParkingLot lot = getOrThrow(lotId);
        ParkingLevel level = findLevelOrThrow(lot, levelId);

        ParkingSlot slot = new ParkingSlot();
        slot.setId(generateId());
        slot.setSlotType(type);
        slot.setStatus(SlotStatus.AVAILABLE);

        level.getSlots().add(slot);
        lotRepository.save(lot);

        return slot;
    }

    @Override
    public void removeSlot(Long lotId, Long levelId, Long slotId) {
        ParkingLot lot = getOrThrow(lotId);
        ParkingLevel level = findLevelOrThrow(lot, levelId);

        level.getSlots().removeIf(s -> s.getId().equals(slotId));
        lotRepository.save(lot);
    }

    @Override
    public void updateSlotStatus(Long lotId, Long levelId, Long slotId, SlotStatus status) {
        ParkingLot lot = getOrThrow(lotId);
        ParkingLevel level = findLevelOrThrow(lot, levelId);
        ParkingSlot slot = findSlotOrThrow(level, slotId);

        slot.setStatus(status);
        lotRepository.save(lot);
    }

    private ParkingLot getOrThrow(Long lotId) {
        return lotRepository.findById(lotId)
                .orElseThrow(() -> new IllegalArgumentException("Parking lot not found"));
    }

    private ParkingLevel findLevelOrThrow(ParkingLot lot, Long levelId) {
        return lot.getLevels().stream()
                .filter(l -> l.getId().equals(levelId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Level not found"));
    }

    private ParkingSlot findSlotOrThrow(ParkingLevel level, Long slotId) {
        return level.getSlots().stream()
                .filter(s -> s.getId().equals(slotId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Slot not found"));
    }

    private Long generateId() {
        return UUID.randomUUID().getMostSignificantBits() & Long.MAX_VALUE;
    }
}