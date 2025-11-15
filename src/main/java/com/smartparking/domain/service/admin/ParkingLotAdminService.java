package com.smartparking.domain.service.admin;

import com.smartparking.domain.enums.SlotStatus;
import com.smartparking.domain.enums.SlotType;
import com.smartparking.domain.model.ParkingLevel;
import com.smartparking.domain.model.ParkingLot;
import com.smartparking.domain.model.ParkingSlot;

public interface ParkingLotAdminService {
    ParkingLot createParkingLot(String name);

    void deleteParkingLot(Long lotId);

    ParkingLevel addLevel(Long lotId);

    void removeLevel(Long lotId, Long levelId);

    ParkingSlot addSlot(Long lotId, Long levelId, SlotType type);

    void removeSlot(Long lotId, Long levelId, Long slotId);

    void updateSlotStatus(Long lotId, Long levelId, Long slotId, SlotStatus status);
}
