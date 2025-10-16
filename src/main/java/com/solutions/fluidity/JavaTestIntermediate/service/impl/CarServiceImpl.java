package com.solutions.fluidity.JavaTestIntermediate.service.impl;

import com.solutions.fluidity.JavaTestIntermediate.domain.CarDto;
import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleStatType;
import com.solutions.fluidity.JavaTestIntermediate.exceptions.RecordNotFoundException;
import com.solutions.fluidity.JavaTestIntermediate.exceptions.IllegalArgumentException;
import com.solutions.fluidity.JavaTestIntermediate.model.Car;
import com.solutions.fluidity.JavaTestIntermediate.model.CarStats;
import com.solutions.fluidity.JavaTestIntermediate.repository.CarRepository;
import com.solutions.fluidity.JavaTestIntermediate.service.CarService;
import com.solutions.fluidity.JavaTestIntermediate.service.CarStatsService;
import com.solutions.fluidity.JavaTestIntermediate.utils.ValidationUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarServiceImpl implements CarService {
    private final CarRepository carRepository;
    private final CarStatsService carStatsService;

    public CarServiceImpl(CarRepository carRepository, CarStatsService carStatsService) {
        this.carRepository = carRepository;
        this.carStatsService = carStatsService;
    }

    @Override
    public void addCargo(CarDto car, int kgs) {
        if (ValidationUtil.validateVehicleType(car.getVehicleType(), kgs)) {
            Car carEntity = new Car();
            carEntity.setCargoSpace(kgs);
            carEntity.setVehicleType(car.getVehicleType());
            Car savedCar = carRepository.save(carEntity);
            this.generateCarStats(savedCar, VehicleStatType.ADDED_CARGO);
        } else {
            throw new IllegalArgumentException("too heavy");
        }
    }


    @Override
    public void fillUpPetrol(long carId) {
        Optional<Car> optionalCar = carRepository.findById(carId);
        if (optionalCar.isEmpty()) {
           throw  new RecordNotFoundException("Car not found");
        }
        Car car = optionalCar.get();
        this.generateCarStats(car, VehicleStatType.FILLED_UP_PETROL);
    }

    @Override
    public void changeOil(long carId) {
        Optional<Car> optionalCar = carRepository.findById(carId);
        if (optionalCar.isEmpty()) {
            throw  new RecordNotFoundException("Car not found");
        }
        Car car = optionalCar.get();
        this.generateCarStats(car, VehicleStatType.CHANGED_OIL);
    }

    @Override
    public void drive(long carId) {
        Optional<Car> optionalCar = carRepository.findById(carId);
        if (optionalCar.isEmpty()) {
            throw  new RecordNotFoundException("Car not found");
        }
        Car car = optionalCar.get();
        this.generateCarStats(car, VehicleStatType.DROVE);
    }

    @Override
    public void printStats(long carId) {
        List<CarStats> carStats = carStatsService.getCarStats(carId);
        carStats.forEach(carStat -> System.out.println(carStat.getStats()));
    }

    private void generateCarStats(com.solutions.fluidity.JavaTestIntermediate.model.Car car, VehicleStatType statType) {
        CarStats carStats = new CarStats();
        carStats.setCar(car);
        carStats.setStats(statType.toString());
        carStatsService.createStatEntry(carStats);
    }
}
