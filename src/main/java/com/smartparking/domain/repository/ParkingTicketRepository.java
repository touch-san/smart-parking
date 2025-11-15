package com.smartparking.domain.repository;

import com.smartparking.domain.model.ParkingTicket;

import java.util.Optional;

public interface ParkingTicketRepository {
    ParkingTicket save(ParkingTicket ticket);

    Optional<ParkingTicket> findActiveByLicense(String license);
}
