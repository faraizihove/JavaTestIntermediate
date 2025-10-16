package com.solutions.fluidity.JavaTestIntermediate.utils;

import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleType;
import com.solutions.fluidity.JavaTestIntermediate.exceptions.IllegalArgumentException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilTest {

    @Test
    void validateVehicleType_WithNullVehicleType_ShouldThrowException() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> ValidationUtil.validateVehicleType(null, 100)
        );
        assertEquals("Vehicle type cannot be null", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    void validateVehicleType_WithInvalidKgs_ShouldReturnFalse(int invalidKgs) {
        // Act & Assert for all vehicle types
        for (VehicleType type : VehicleType.values()) {
            assertFalse(ValidationUtil.validateVehicleType(type, invalidKgs));
        }
    }

    @ParameterizedTest
    @MethodSource("provideCarTestCases")
    void validateVehicleType_ForCarTypes_ShouldReturnExpected(VehicleType type, int kgs, boolean expected) {
        // Act
        boolean result = ValidationUtil.validateVehicleType(type, kgs);
        
        // Assert
        assertEquals(expected, result);
    }

    private static Stream<Arguments> provideCarTestCases() {
        return Stream.of(
            // CAR type tests
            Arguments.of(VehicleType.CAR, 500, true),      // Max weight for CAR
            Arguments.of(VehicleType.CAR, 501, false),     // Exceeds max weight for CAR
            Arguments.of(VehicleType.CAR, 250, true),      // Within limit for CAR
            
            // ELECTRIC_CAR type tests (same limits as CAR)
            Arguments.of(VehicleType.ELECTRIC_CAR, 500, true),
            Arguments.of(VehicleType.ELECTRIC_CAR, 501, false),
            Arguments.of(VehicleType.ELECTRIC_CAR, 250, true),
            
            // TRUCK type tests
            Arguments.of(VehicleType.TRUCK, 18000, true),  // Max weight for TRUCK
            Arguments.of(VehicleType.TRUCK, 18001, false), // Exceeds max weight for TRUCK
            Arguments.of(VehicleType.TRUCK, 10000, true)   // Within limit for TRUCK
        );
    }

    @Test
    void validateVehicleType_WithValidInputs_ShouldNotThrowException() {
        // Act & Assert - no exception should be thrown
        assertDoesNotThrow(() -> {
            ValidationUtil.validateVehicleType(VehicleType.CAR, 100);
            ValidationUtil.validateVehicleType(VehicleType.ELECTRIC_CAR, 200);
            ValidationUtil.validateVehicleType(VehicleType.TRUCK, 10000);
        });
    }
}
