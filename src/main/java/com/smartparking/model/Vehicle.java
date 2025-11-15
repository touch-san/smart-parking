package com.smartparking.model;

import com.smartparking.model.enums.VehicleType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Vehicle {
    private String licensePlate;
    private VehicleType type;
}
