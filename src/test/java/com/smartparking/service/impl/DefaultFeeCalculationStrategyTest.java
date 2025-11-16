package com.smartparking.service.impl;

import com.smartparking.model.ParkingTicket;
import com.smartparking.model.Vehicle;
import com.smartparking.model.enums.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class DefaultFeeCalculationStrategyTest {
    private DefaultFeeCalculationStrategy strategy;

    @BeforeEach
    void setup() {
        strategy = new DefaultFeeCalculationStrategy();
    }

    @Test
    void calculatesAtLeastOneMinute() {
        //Arrange
        ParkingTicket ticket = ticketOf(VehicleType.CAR, time(10, 0));

        //Act
        BigDecimal fee = strategy.calculateFee(ticket, time(10, 0));

        //Assert
        assertEquals(BigDecimal.valueOf(2), fee);
    }

    @Test
    void roundsUpToNextHour() {
        //Arrange
        ParkingTicket ticket = ticketOf(VehicleType.CAR, time(10, 0));

        //Act
        BigDecimal fee = strategy.calculateFee(ticket, time(11, 1));

        //Assert
        assertEquals(BigDecimal.valueOf(4), fee);
    }

    static Stream<Arguments> data() {
        return Stream.of(
                arguments(VehicleType.MOTORCYCLE, 1),
                arguments(VehicleType.CAR, 2),
                arguments(VehicleType.TRUCK, 3)
        );
    }

    @ParameterizedTest
    @MethodSource("data")
    void calculatesFee_PerVehicleType(VehicleType vehicleType, int expectedFee) {
        //Arrange
        ParkingTicket ticket = ticketOf(vehicleType, time(10, 0));

        //Act
        BigDecimal fee = strategy.calculateFee(ticket, time(11, 0));

        //Assert
        assertEquals(BigDecimal.valueOf(expectedFee), fee);
    }

    private ParkingTicket ticketOf(VehicleType type, LocalDateTime entryTime) {
        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate("A1");
        vehicle.setType(type);
        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);
        ticket.setId(1L);
        ticket.setEntryTime(entryTime);
        return ticket;
    }

    private LocalDateTime time(int hour, int minute) {
        return LocalDateTime.of(2025, 1, 1, hour, minute);
    }
}