package com.solutions.fluidity.JavaTestIntermediate.service.impl;

import com.solutions.fluidity.JavaTestIntermediate.domain.CarDto;
import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleStatType;
import com.solutions.fluidity.JavaTestIntermediate.enums.VehicleType;
import com.solutions.fluidity.JavaTestIntermediate.exceptions.IllegalArgumentException;
import com.solutions.fluidity.JavaTestIntermediate.exceptions.RecordNotFoundException;
import com.solutions.fluidity.JavaTestIntermediate.model.Car;
import com.solutions.fluidity.JavaTestIntermediate.model.CarStats;
import com.solutions.fluidity.JavaTestIntermediate.repository.CarRepository;
import com.solutions.fluidity.JavaTestIntermediate.service.CarStatsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarServiceImplTest {

    @Mock
    private CarRepository carRepository;

    @Mock
    private CarStatsService carStatsService;

    @InjectMocks
    private CarServiceImpl carService;

    private Car testCar;
    private CarDto testCarDto;

    @BeforeEach
    void setUp() {
        testCar = new Car();
        testCar.setId(1L);
        testCar.setVehicleType(VehicleType.CAR);
        testCar.setCargoSpace(100);

        testCarDto = new CarDto();
        testCarDto.setVehicleType(VehicleType.CAR);
    }

    @Test
    void addCargo_WithValidWeight_ShouldSaveCar() {
        // Arrange
        int validKgs = 100;
        when(carRepository.save(any(Car.class))).thenReturn(testCar);

        // Act
        carService.addCargo(testCarDto, validKgs);

        // Assert
        verify(carRepository, times(1)).save(any(Car.class));
        verify(carStatsService, times(1)).createStatEntry(any(CarStats.class));
    }

    @Test
    void addCargo_WithInvalidWeight_ShouldThrowException() {
        // Arrange
        int invalidKgs = 1000;
        testCarDto.setVehicleType(VehicleType.CAR);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> 
            carService.addCargo(testCarDto, invalidKgs)
        );
        verify(carRepository, never()).save(any(Car.class));
        verify(carStatsService, never()).createStatEntry(any(CarStats.class));
    }

    @Test
    void fillUpPetrol_WithValidCar_ShouldGenerateStat() {
        // Arrange
        when(carRepository.findById(1L)).thenReturn(Optional.of(testCar));

        // Act
        carService.fillUpPetrol(1L);

        // Assert
        verify(carStatsService, times(1)).createStatEntry(argThat(stat -> 
            stat.getStats().equals(VehicleStatType.FILLED_UP_PETROL.toString())
        ));
    }

    @Test
    void fillUpPetrol_WithInvalidCar_ShouldThrowException() {
        // Arrange
        when(carRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RecordNotFoundException.class, () -> 
            carService.fillUpPetrol(999L)
        );
        verify(carStatsService, never()).createStatEntry(any(CarStats.class));
    }

    @Test
    void changeOil_WithValidCar_ShouldGenerateStat() {
        // Arrange
        when(carRepository.findById(1L)).thenReturn(Optional.of(testCar));

        // Act
        carService.changeOil(1L);

        // Assert
        verify(carStatsService, times(1)).createStatEntry(argThat(stat -> 
            stat.getStats().equals(VehicleStatType.CHANGED_OIL.toString())
        ));
    }

    @Test
    void changeOil_WithInvalidCar_ShouldThrowException() {
        // Arrange
        long invalidCarId = 999L;
        when(carRepository.findById(invalidCarId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RecordNotFoundException.class, () -> 
            carService.changeOil(invalidCarId)
        );
        verify(carStatsService, never()).createStatEntry(any(CarStats.class));
    }

    @Test
    void drive_WithValidCar_ShouldGenerateStat() {
        // Arrange
        when(carRepository.findById(1L)).thenReturn(Optional.of(testCar));

        // Act
        carService.drive(1L);

        // Assert
        verify(carStatsService, times(1)).createStatEntry(argThat(stat -> 
            stat.getStats().equals(VehicleStatType.DROVE.toString())
        ));
    }

    @Test
    void drive_WithInvalidCar_ShouldThrowException() {
        // Arrange
        long invalidCarId = 999L;
        when(carRepository.findById(invalidCarId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RecordNotFoundException.class, () -> 
            carService.drive(invalidCarId)
        );
        verify(carStatsService, never()).createStatEntry(any(CarStats.class));
    }

    @Test
    void printStats_WithValidCar_ShouldPrintStats() {
        // Arrange
        List<CarStats> stats = new ArrayList<>();
        CarStats stat = new CarStats();
        stat.setStats("Test stat");
        stats.add(stat);
        when(carStatsService.getCarStats(1L)).thenReturn(stats);

        // Act
        carService.printStats(1L);

        // Assert
        verify(carStatsService, times(1)).getCarStats(1L);
    }

}
