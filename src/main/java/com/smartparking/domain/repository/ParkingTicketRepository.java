package com.smartparking.domain.repository;

import com.smartparking.domain.model.ParkingTicket;

import java.util.List;
import java.util.Optional;

public interface ParkingTicketRepository {
    ParkingTicket save(ParkingTicket ticket);

    Optional<ParkingTicket> findActiveByLicense(String licensePlate);

    List<ParkingTicket> findAllActive();

    void delete(ParkingTicket ticket);
}
