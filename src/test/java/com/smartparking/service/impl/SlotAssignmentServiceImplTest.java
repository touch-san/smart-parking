package com.smartparking.service.impl;

import com.smartparking.model.ParkingLevel;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.enums.SlotStatus;
import com.smartparking.model.enums.SlotType;
import com.smartparking.model.enums.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class SlotAssignmentServiceImplTest {
    private SlotAssignmentServiceImpl service;

    @BeforeEach
    void setup() {
        service = new SlotAssignmentServiceImpl();
    }

    @Test
    void findsAvailableCompactSlotForCar() {
        //Arrange
        ParkingLot lot = lotWithLevels(
                levelWithSlots(
                        slot(SlotType.COMPACT, SlotStatus.AVAILABLE),
                        slot(SlotType.LARGE, SlotStatus.AVAILABLE)
                )
        );

        //Act
        Optional<ParkingSlot> result = service.findAvailableSlot(lot, VehicleType.CAR);

        //Assert
        assertTrue(result.isPresent());
        assertEquals(SlotType.COMPACT, result.get().getSlotType());
    }

    @Test
    void findsAvailableMotorcycleSlot() {
        //Arrange
        ParkingLot lot = lotWithLevels(
                levelWithSlots(
                        slot(SlotType.MOTORCYCLE, SlotStatus.AVAILABLE),
                        slot(SlotType.COMPACT, SlotStatus.AVAILABLE)
                )
        );

        //Act
        Optional<ParkingSlot> result = service.findAvailableSlot(lot, VehicleType.MOTORCYCLE);

        //Assert
        assertTrue(result.isPresent());
        assertEquals(SlotType.MOTORCYCLE, result.get().getSlotType());
    }

    @Test
    void findsAvailableLargeSlotForTruck() {
        //Arrange
        ParkingLot lot = lotWithLevels(
                levelWithSlots(
                        slot(SlotType.LARGE, SlotStatus.AVAILABLE),
                        slot(SlotType.COMPACT, SlotStatus.AVAILABLE)
                )
        );

        //Act
        Optional<ParkingSlot> result = service.findAvailableSlot(lot, VehicleType.TRUCK);

        //Assert
        assertTrue(result.isPresent());
        assertEquals(SlotType.LARGE, result.get().getSlotType());
    }

    @Test
    void returnsEmptyWhenNoCompatibleSlotExists() {
        //Arrange
        ParkingLot lot = lotWithLevels(
                levelWithSlots(
                        slot(SlotType.LARGE, SlotStatus.AVAILABLE),
                        slot(SlotType.COMPACT, SlotStatus.AVAILABLE)
                )
        );

        //Act
        Optional<ParkingSlot> result = service.findAvailableSlot(lot, VehicleType.MOTORCYCLE);

        //Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void returnsEmptyWhenMatchingSlotIsUnavailable() {
        //Arrnage
        ParkingLot lot = lotWithLevels(
                levelWithSlots(
                        slot(SlotType.COMPACT, SlotStatus.OCCUPIED),
                        slot(SlotType.COMPACT, SlotStatus.UNAVAILABLE)
                )
        );

        //Act
        Optional<ParkingSlot> result = service.findAvailableSlot(lot, VehicleType.CAR);

        //Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void choosesFirstAvailableSlotAcrossLevels() {
        //Arrange
        ParkingLevel level1 = levelWithSlots(
                slot(SlotType.COMPACT, SlotStatus.AVAILABLE)
        );
        ParkingLevel level2 = levelWithSlots(
                slot(SlotType.COMPACT, SlotStatus.AVAILABLE)
        );

        ParkingLot lot = lotWithLevels(level1, level2);

        //Act
        Optional<ParkingSlot> result = service.findAvailableSlot(lot, VehicleType.CAR);

        //Assert
        assertTrue(result.isPresent());
        assertSame(level1.getSlots().getFirst(), result.get());
    }

    private ParkingLot lotWithLevels(ParkingLevel... levels) {
        ParkingLot lot = new ParkingLot();
        lot.setLevels(List.of(levels));
        return lot;
    }

    private ParkingLevel levelWithSlots(ParkingSlot... slots) {
        ParkingLevel level = new ParkingLevel();
        level.setSlots(List.of(slots));
        return level;
    }

    private ParkingSlot slot(SlotType type, SlotStatus status) {
        ParkingSlot slot = new ParkingSlot();
        slot.setSlotType(type);
        slot.setStatus(status);
        return slot;
    }
}