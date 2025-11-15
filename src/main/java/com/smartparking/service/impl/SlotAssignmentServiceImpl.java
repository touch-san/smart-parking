package com.smartparking.service.impl;

import com.smartparking.model.ParkingLevel;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.enums.SlotStatus;
import com.smartparking.model.enums.SlotType;
import com.smartparking.model.enums.VehicleType;
import com.smartparking.service.SlotAssignmentService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SlotAssignmentServiceImpl implements SlotAssignmentService {

    @Override
    public Optional<ParkingSlot> findAvailableSlot(ParkingLot lot, VehicleType vehicleType) {
        SlotType needed = determineCompatibility(vehicleType);
        for (ParkingLevel level : lot.getLevels()) {
            for (ParkingSlot slot : level.getSlots()) {
                if (slot.getStatus() == SlotStatus.AVAILABLE
                        && slot.getSlotType() == needed) {
                    return Optional.of(slot);
                }
            }
        }
        return Optional.empty();
    }

    private SlotType determineCompatibility(VehicleType type) {
        return switch (type) {
            case CAR -> SlotType.COMPACT;
            case MOTORCYCLE -> SlotType.MOTORCYCLE;
            case TRUCK -> SlotType.LARGE;
        };
    }
}
