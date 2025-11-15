package com.smartparking.service.impl;

import com.smartparking.model.enums.VehicleType;
import com.smartparking.model.ParkingTicket;
import com.smartparking.service.FeeCalculationStrategy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class DefaultFeeCalculationStrategy implements FeeCalculationStrategy {

    private static final Map<VehicleType, BigDecimal> RATES = Map.of(
            VehicleType.MOTORCYCLE, BigDecimal.valueOf(1),
            VehicleType.CAR, BigDecimal.valueOf(2),
            VehicleType.TRUCK, BigDecimal.valueOf(3)
    );

    @Override
    public BigDecimal calculateFee(ParkingTicket ticket, LocalDateTime exitTime) {

        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        if (minutes <= 0) minutes = 1;

        long hours = (minutes + 59) / 60;

        BigDecimal rate = RATES.getOrDefault(ticket.getVehicle().getType(), BigDecimal.ZERO);
        return rate.multiply(BigDecimal.valueOf(hours));
    }

}