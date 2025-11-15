package com.smartparking.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ParkingLevel {
    private Long id;
    private List<ParkingSlot> slots;
}
