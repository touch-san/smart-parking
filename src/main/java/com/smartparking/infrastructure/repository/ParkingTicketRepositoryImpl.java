package com.smartparking.infrastructure.repository;

import com.smartparking.domain.model.ParkingTicket;
import com.smartparking.domain.repository.ParkingTicketRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ParkingTicketRepositoryImpl implements ParkingTicketRepository {
    private final ConcurrentMap<String, ParkingTicket> activeTickets = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public ParkingTicket save(ParkingTicket ticket) {
        if (ticket.getId() == null) {
            ticket.setId(idGenerator.getAndIncrement());
        }

        activeTickets.put(ticket.getLicensePlate(), deepCopy(ticket));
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
                .map(this::deepCopy)
                .toList();
    }

    @Override
    public void delete(ParkingTicket ticket) {
        activeTickets.remove(ticket.getLicensePlate());
    }

    private ParkingTicket deepCopy(ParkingTicket original) {
        if (original == null) return null;

        ParkingTicket copy = new ParkingTicket();
        copy.setId(original.getId());
        copy.setLicensePlate(original.getLicensePlate());
        copy.setSlotId(original.getSlotId());
        copy.setLevelId(original.getLevelId());
        copy.setEntryTime(original.getEntryTime());
        copy.setExitTime(original.getExitTime());
        copy.setVehicleType(original.getVehicleType());
        return copy;
    }

}
