package com.smartparking.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ParkingLevel {
    private Long id;
    private List<ParkingSlot> slots = new ArrayList<>();
}
