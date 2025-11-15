package com.smartparking.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CheckOutResponse {
    public String licensePlate;
    public Long slotId;
    public Long levelId;
    public LocalDateTime entryTime;
    public LocalDateTime exitTime;
    public BigDecimal fee;
}