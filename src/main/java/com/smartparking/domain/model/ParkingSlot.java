package com.smartparking.domain.model;

import com.smartparking.domain.enums.SlotStatus;
import com.smartparking.domain.enums.SlotType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSlot {
    private Long id;
    private SlotType slotType;
    private SlotStatus status;
}
