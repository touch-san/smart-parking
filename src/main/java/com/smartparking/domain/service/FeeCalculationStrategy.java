package com.smartparking.domain.service;

import com.smartparking.domain.model.ParkingTicket;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface FeeCalculationStrategy {
    BigDecimal calculateFee(ParkingTicket ticket, LocalDateTime exitTime);
}