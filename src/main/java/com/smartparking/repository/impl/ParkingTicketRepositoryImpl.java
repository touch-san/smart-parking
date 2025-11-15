package com.smartparking.repository.impl;

import com.smartparking.model.ParkingTicket;
import com.smartparking.repository.ParkingTicketRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import static com.smartparking.model.ParkingTicket.deepCopy;

@Repository
public class ParkingTicketRepositoryImpl implements ParkingTicketRepository {
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public ParkingTicket save(ParkingTicket ticket) {
        if (ticket.getId() == null) {
            ticket.setId(idGenerator.getAndIncrement());
        }

        activeTickets.put(ticket.getVehicle().getLicensePlate(), deepCopy(ticket));
        return ticket;
    }

    @Override
    public Optional<ParkingTicket> findActiveByLicense(String licensePlate) {
        ParkingTicket ticket = activeTickets.get(licensePlate);
        return Optional.ofNullable(deepCopy(ticket));
    }

    @Override
    public List<ParkingTicket> findAllActive() {
        return activeTickets.values().stream()
                .map(ParkingTicket::deepCopy)
                .toList();
    }

    @Override
    public void delete(ParkingTicket ticket) {
        activeTickets.remove(ticket.getVehicle().getLicensePlate());
    }

}
