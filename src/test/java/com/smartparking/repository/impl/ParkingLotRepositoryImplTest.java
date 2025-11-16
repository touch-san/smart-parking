package com.smartparking.repository.impl;

import com.smartparking.model.ParkingLot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotRepositoryImplTest {
    private ParkingLotRepositoryImpl repository;

    @BeforeEach
    void setup() {
        repository = new ParkingLotRepositoryImpl();
    }

    @Test
    void save_assignsIdIfNull() {
        //Arrange
        ParkingLot lot = new ParkingLot();
        lot.setName("Lot A");

        //Act
        ParkingLot saved = repository.save(lot);

        //Assert
        assertNotNull(saved.getId());
        assertEquals("Lot A", saved.getName());
    }

    @Test
    void save_overwritesExisting() {
        //Arrange
        ParkingLot lot = new ParkingLot();
        lot.setId(1L);
        lot.setName("Lot A");

        ParkingLot updated = new ParkingLot();
        updated.setId(1L);
        updated.setName("Updated");

        //Act
        repository.save(lot);
        repository.save(updated);
        Optional<ParkingLot> found = repository.findById(1L);

        //Assert
        assertTrue(found.isPresent());
        assertEquals("Updated", found.get().getName());
    }

    @Test
    void findById_returnsDeepCopy() {
        //Arrange
        ParkingLot lot = new ParkingLot();
        lot.setName("Lot A");
        repository.save(lot);

        //Act
        ParkingLot found = repository.findById(lot.getId()).orElseThrow();
        found.setName("Changed outside");

        //Assert
        ParkingLot again = repository.findById(lot.getId()).orElseThrow();
        assertEquals("Lot A", again.getName());
    }

    @Test
    void findById_notFoundReturnsEmpty() {
        //Act & Assert
        Optional<ParkingLot> result = repository.findById(999L);
        assertTrue(result.isEmpty());
    }

    @Test
    void deleteById_removesExisting() {
        //Arrange
        ParkingLot lot = new ParkingLot();
        repository.save(lot);

        //Act
        repository.deleteById(lot.getId());

        //Assert
        assertTrue(repository.findById(lot.getId()).isEmpty());
    }

    @Test
    void deleteById_nonExistingThrows() {
        //Act & Assert
        assertThrows(IllegalStateException.class, () ->
                repository.deleteById(123L)
        );
    }

}