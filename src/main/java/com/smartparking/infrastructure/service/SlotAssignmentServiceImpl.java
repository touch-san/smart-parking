package com.smartparking.infrastructure.service;

import com.smartparking.domain.enums.SlotStatus;
import com.smartparking.domain.enums.SlotType;
import com.smartparking.domain.enums.VehicleType;
import com.smartparking.domain.model.ParkingLevel;
import com.smartparking.domain.model.ParkingLot;
import com.smartparking.domain.model.ParkingSlot;
import com.smartparking.domain.service.SlotAssignmentService;
import org.springframework.stereotype.Service;

@Service
public class SlotAssignmentServiceImpl implements SlotAssignmentService {

    @Override
    public ParkingSlot findAvailableSlot(ParkingLot lot, VehicleType vehicleType) {

        SlotType needed = determineCompatibility(vehicleType);

        for (ParkingLevel level : lot.getLevels()) {
            for (ParkingSlot slot : level.getSlots()) {
                if (slot.getStatus() == SlotStatus.AVAILABLE &&
                        slot.getSlotType() == needed) {
                    return slot;
                }
            }
        }
        return null;
    }

    private SlotType determineCompatibility(VehicleType type) {
        return switch (type) {
            case CAR -> SlotType.COMPACT;
            case MOTORCYCLE -> SlotType.MOTORCYCLE;
            case TRUCK -> SlotType.LARGE;
        };
    }
}
