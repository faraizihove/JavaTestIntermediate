package com.solutions.fluidity.JavaTestIntermediate.enums;

public enum VehicleStatType {
    ADDED_CARGO("Added cargo"),
    FILLED_UP_PETROL("Filled up petrol"),
    CHANGED_OIL("Changed oil"),
    DROVE("Drove");

    private final String statType;

    VehicleStatType(String statType) {
        this.statType = statType;
    }
}
