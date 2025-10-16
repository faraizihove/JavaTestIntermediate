package com.solutions.fluidity.JavaTestIntermediate.model;

import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private int cargoSpace;
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
}
