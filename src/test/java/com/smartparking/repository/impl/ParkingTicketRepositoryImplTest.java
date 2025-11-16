package com.smartparking.repository.impl;

import com.smartparking.model.ParkingTicket;
import com.smartparking.model.Vehicle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ParkingTicketRepositoryImplTest {
    private ParkingTicketRepositoryImpl repository;

    @BeforeEach
    void setup() {
        repository = new ParkingTicketRepositoryImpl();
    }

    @Test
    void save_assignsIdIfNull() {
        //Arrange
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("AA1111");
        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);

        //Act
        ParkingTicket saved = repository.save(ticket);

        //Assert
        assertNotNull(saved.getId());
        assertEquals("AA1111", saved.getVehicle().getLicensePlate());
    }

    @Test
    void save_overwritesTicketForSameVehicle() {
        //Arrange
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("AA1111");
        ParkingTicket t1 = new ParkingTicket();
        t1.setVehicle(vehicle);
        t1.setEntryTime(LocalDateTime.MAX);
        repository.save(t1);

        //Act
        Optional<ParkingTicket> found = repository.findActiveByLicense("AA1111");

        //Assert
        assertTrue(found.isPresent());
        assertEquals(LocalDateTime.MAX, found.get().getEntryTime());
    }

    @Test
    void findActiveByLicense_returnsDeepCopy() {
        //Arrange
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("AA1111");

        ParkingTicket t = new ParkingTicket();
        t.setVehicle(vehicle);
        repository.save(t);

        //Act
        ParkingTicket found = repository.findActiveByLicense("AA1111").orElseThrow();
        found.setEntryTime(LocalDateTime.MAX);

        //Assert
        ParkingTicket again = repository.findActiveByLicense("AA1111").orElseThrow();
        assertNotEquals(LocalDateTime.MAX, again.getEntryTime());
    }

    @Test
    void findActiveByLicense_returnsEmptyIfNotExists() {
        //Act & Assert
        Optional<ParkingTicket> result = repository.findActiveByLicense("NONE");
        assertTrue(result.isEmpty());
    }

    @Test
    void findAllActive_returnsDeepCopies() {
        //Arrange
        Vehicle v1 = new Vehicle();
        v1.setLicensePlate("A1");
        ParkingTicket t1 = new ParkingTicket();
        t1.setVehicle(v1);

        Vehicle v2 = new Vehicle();
        v2.setLicensePlate("A2");
        ParkingTicket t2 = new ParkingTicket();
        t2.setVehicle(v2);
        repository.save(t1);
        repository.save(t2);

        //Act & Assert
        List<ParkingTicket> all = repository.findAllActive();
        assertEquals(2, all.size());

        all.getFirst().setEntryTime(LocalDateTime.MAX);

        List<ParkingTicket> again = repository.findAllActive();
        assertNotEquals(LocalDateTime.MAX, again.getFirst().getEntryTime());
    }

    @Test
    void delete_removesActiveTicket() {
        //Arrange
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("AA1111");
        ParkingTicket t = new ParkingTicket();
        t.setVehicle(vehicle);
        t.setId(1L);

        repository.save(t);

        //Act
        repository.delete(t);

        //Assert
        assertTrue(repository.findActiveByLicense("AA1111").isEmpty());
    }

    @Test
    void delete_nonExistingDoesNothing() {
        //Arrange
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("AA1111");
        ParkingTicket t = new ParkingTicket();
        t.setVehicle(vehicle);
        t.setId(1L);

        //Act & Assert
        assertDoesNotThrow(() -> repository.delete(t));
    }
}