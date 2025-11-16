package com.smartparking.service.impl;

import com.smartparking.model.ParkingLevel;
import com.smartparking.model.ParkingLot;
import com.smartparking.model.ParkingSlot;
import com.smartparking.model.enums.SlotStatus;
import com.smartparking.model.enums.SlotType;
import com.smartparking.repository.ParkingLotRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ParkingLotAdminServiceImplTest {
    private ParkingLotRepository repository;
    private ParkingLotAdminServiceImpl service;

    @BeforeEach
    void setup() {
        repository = mock(ParkingLotRepository.class);
        service = new ParkingLotAdminServiceImpl(repository);
    }

    @Test
    void createParkingLot_createsAndSavesLot() {
        //Arrange
        ParkingLot savedLot = new ParkingLot();
        savedLot.setId(1L);
        savedLot.setName("Lot A");
        when(repository.save(any(ParkingLot.class))).thenReturn(savedLot);

        //Act
        ParkingLot result = service.createParkingLot("Lot A");

        //Assert
        assertEquals(1L, result.getId());
        assertEquals("Lot A", result.getName());
        assertNotNull(result.getLevels());
        assertTrue(result.getLevels().isEmpty());

        verify(repository).save(any(ParkingLot.class));
    }

    @Test
    void deleteParkingLot_delegatesToRepository() {
        //Act
        service.deleteParkingLot(10L);

        //Assert
        verify(repository).deleteById(10L);
    }

    @Test
    void addLevel_addsNewLevelToLot() {
        //Arrange
        ParkingLot lot = new ParkingLot();
        lot.setId(5L);
        lot.setLevels(new ArrayList<>());

        when(repository.findById(5L)).thenReturn(Optional.of(lot));
        when(repository.save(any(ParkingLot.class))).thenReturn(lot);

        //Act
        ParkingLevel level = service.addLevel(5L);

        //Assert
        assertNotNull(level.getId());
        assertNotNull(level.getSlots());
        assertTrue(level.getSlots().isEmpty());
        assertEquals(1, lot.getLevels().size());

        verify(repository).save(lot);
    }

    @Test
    void addLevel_throwsIfLotNotFound() {
        //Arrange
        when(repository.findById(999L)).thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                service.addLevel(999L)
        );
    }

    @Test
    void removeLevel_removesLevelAndSavesLot() {
        //Arrange
        ParkingLevel level1 = new ParkingLevel();
        level1.setId(101L);

        ParkingLot lot = new ParkingLot();
        lot.setId(5L);
        lot.setLevels(new ArrayList<>(java.util.List.of(level1)));

        when(repository.findById(5L)).thenReturn(Optional.of(lot));

        //Act
        service.removeLevel(5L, 101L);

        //Assert
        assertTrue(lot.getLevels().isEmpty());
        verify(repository).save(lot);
    }

    @Test
    void addSlot_addsSlotToLevel() {
        //Arrange
        ParkingLevel level = new ParkingLevel();
        level.setId(200L);
        level.setSlots(new ArrayList<>());

        ParkingLot lot = new ParkingLot();
        lot.setId(5L);
        lot.setLevels(new ArrayList<>(java.util.List.of(level)));

        when(repository.findById(5L)).thenReturn(Optional.of(lot));
        when(repository.save(any(ParkingLot.class))).thenReturn(lot);

        //Act
        ParkingSlot slot = service.addSlot(5L, 200L, SlotType.COMPACT);

        //Assert
        assertEquals(SlotType.COMPACT, slot.getSlotType());
        assertEquals(SlotStatus.AVAILABLE, slot.getStatus());
        assertNotNull(slot.getId());
        assertEquals(1, level.getSlots().size());

        verify(repository).save(lot);
    }

    @Test
    void addSlot_throwsIfLevelNotFound() {
        //Arrange
        ParkingLot lot = new ParkingLot();
        lot.setId(5L);
        lot.setLevels(new ArrayList<>());

        when(repository.findById(5L)).thenReturn(Optional.of(lot));

        //Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                service.addSlot(5L, 999L, SlotType.COMPACT)
        );
    }

    @Test
    void removeSlot_removesSlotAndSaves() {
        //Arrange
        ParkingSlot s1 = new ParkingSlot();
        s1.setId(300L);

        ParkingLevel level = new ParkingLevel();
        level.setId(200L);
        level.setSlots(new ArrayList<>(java.util.List.of(s1)));

        ParkingLot lot = new ParkingLot();
        lot.setId(5L);
        lot.setLevels(new ArrayList<>(java.util.List.of(level)));

        when(repository.findById(5L)).thenReturn(Optional.of(lot));

        //Act
        service.removeSlot(5L, 200L, 300L);

        //Assert
        assertTrue(level.getSlots().isEmpty());
        verify(repository).save(lot);
    }

    @Test
    void updateSlotStatus_updatesStatusAndSaves() {
        //Arrange
        ParkingSlot s1 = new ParkingSlot();
        s1.setId(300L);
        s1.setStatus(SlotStatus.AVAILABLE);

        ParkingLevel level = new ParkingLevel();
        level.setId(200L);
        level.setSlots(new ArrayList<>(java.util.List.of(s1)));

        ParkingLot lot = new ParkingLot();
        lot.setId(5L);
        lot.setLevels(new ArrayList<>(java.util.List.of(level)));

        when(repository.findById(5L)).thenReturn(Optional.of(lot));

        //Act
        service.updateSlotStatus(5L, 200L, 300L, SlotStatus.OCCUPIED);

        //Assert
        assertEquals(SlotStatus.OCCUPIED, s1.getStatus());
        verify(repository).save(lot);
    }

    @Test
    void updateSlotStatus_throwsIfSlotNotFound() {
        //Arrange
        ParkingLevel level = new ParkingLevel();
        level.setId(200L);
        level.setSlots(new ArrayList<>());

        ParkingLot lot = new ParkingLot();
        lot.setId(5L);
        lot.setLevels(new ArrayList<>(java.util.List.of(level)));

        when(repository.findById(5L)).thenReturn(Optional.of(lot));

        //Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                service.updateSlotStatus(5L, 200L, 999L, SlotStatus.AVAILABLE)
        );
    }
}