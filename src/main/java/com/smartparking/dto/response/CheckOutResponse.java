package com.smartparking.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CheckOutResponse {
    public String licensePlate;
    public LocalDateTime entry;
    public LocalDateTime exit;
    public BigDecimal fee;
}