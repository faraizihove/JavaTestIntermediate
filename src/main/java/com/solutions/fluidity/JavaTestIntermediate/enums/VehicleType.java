package com.solutions.fluidity.JavaTestIntermediate.enums;

import lombok.Getter;

@Getter
public enum VehicleType {
    CAR(0),
    ELECTRIC_CAR(1),
    TRUCK(2);

    private final int value;

    VehicleType(int value) {
        this.value = value;
    }

}
