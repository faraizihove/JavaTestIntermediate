package com.solutions.fluidity.JavaTestIntermediate.repository;

import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleType;
import com.solutions.fluidity.JavaTestIntermediate.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
    Car findByVehicleType(VehicleType vehicleType);
}
