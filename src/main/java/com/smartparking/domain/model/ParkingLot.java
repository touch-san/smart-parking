package com.smartparking.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ParkingLot {
    private Long id;
    private String name;
    private List<ParkingLevel> levels;
}
