package com.solutions.fluidity.JavaTestIntermediate.domain;

import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleType;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarDto {
    private int cargoSpace;
    private VehicleType vehicleType;
}
