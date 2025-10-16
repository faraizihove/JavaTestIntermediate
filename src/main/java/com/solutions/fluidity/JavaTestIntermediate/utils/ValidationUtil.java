package com.solutions.fluidity.JavaTestIntermediate.utils;

import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleType;
import com.solutions.fluidity.JavaTestIntermediate.exceptions.IllegalArgumentException;

import java.util.Objects;

public class ValidationUtil {

    public static boolean validateVehicleType(VehicleType vehicleType, int kgs) {
        if (Objects.isNull(vehicleType)) {
            throw new IllegalArgumentException("Vehicle type cannot be null");
        }
        if (kgs <= 0) {
            return false;
        }
        return switch (vehicleType) {
            case CAR, ELECTRIC_CAR -> kgs <= 500;
            case TRUCK -> kgs <= 18000;
            default -> throw new IllegalArgumentException("Unknown vehicle type: " + vehicleType);
        };
    }
}
