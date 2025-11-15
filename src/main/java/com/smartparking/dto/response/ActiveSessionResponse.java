package com.smartparking.dto.response;

import java.time.LocalDateTime;

public class ActiveSessionResponse {
    public String licensePlate;
    public Long slotId;
    public Long levelId;
    public LocalDateTime entryTime;
}
