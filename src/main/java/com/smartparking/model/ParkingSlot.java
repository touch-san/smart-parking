package com.smartparking.model;

import com.smartparking.model.enums.SlotStatus;
import com.smartparking.model.enums.SlotType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSlot {
    private Long id;
    private SlotType slotType;
    private SlotStatus status;
}
