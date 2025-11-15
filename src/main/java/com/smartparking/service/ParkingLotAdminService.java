package com.smartparking.service;

import com.smartparking.model.enums.SlotStatus;
import com.smartparking.model.enums.SlotType;
import com.smartparking.model.ParkingLevel;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;

public interface ParkingLotAdminService {
    ParkingLot createParkingLot(String name);

    void deleteParkingLot(Long lotId);

    ParkingLevel addLevel(Long lotId);

    void removeLevel(Long lotId, Long levelId);

    ParkingSlot addSlot(Long lotId, Long levelId, SlotType type);

    void removeSlot(Long lotId, Long levelId, Long slotId);

    void updateSlotStatus(Long lotId, Long levelId, Long slotId, SlotStatus status);
}
