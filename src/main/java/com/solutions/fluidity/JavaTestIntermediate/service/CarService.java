package com.solutions.fluidity.JavaTestIntermediate.service;

import com.solutions.fluidity.JavaTestIntermediate.domain.CarDto;

public interface CarService {
    void addCargo(CarDto car, int kgs);
    void fillUpPetrol(long carId);
    void changeOil(long carId);
    void drive(long carId);
    void printStats(long carId);
}
