package com.solutions.fluidity.JavaTestIntermediate.controller;

import com.solutions.fluidity.JavaTestIntermediate.domain.CarDto;
import com.solutions.fluidity.JavaTestIntermediate.service.CarService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CarControllerTest {

    @Mock
    private CarService carService;

    @InjectMocks
    private CarController carController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addCargo_ShouldReturnSuccessMessage() {
        // Arrange
        CarDto carDto = new CarDto();
        int kgs = 100;
        doNothing().when(carService).addCargo(any(CarDto.class), eq(kgs));

        // Act
        ResponseEntity<String> response = carController.addCargo(carDto, kgs);

        // Assert
        assertEquals("Cargo successfully added", response.getBody());
        verify(carService, times(1)).addCargo(any(CarDto.class), eq(kgs));
    }

    @Test
    void fillUpPetrol_ShouldReturnSuccessMessage() {
        // Arrange
        long carId = 1L;
        doNothing().when(carService).fillUpPetrol(eq(carId));

        // Act
        ResponseEntity<String> response = carController.fillUpPetrol(carId);

        // Assert
        assertEquals("Petrol successfully filled", response.getBody());
        verify(carService, times(1)).fillUpPetrol(eq(carId));
    }

    @Test
    void changeOil_ShouldReturnSuccessMessage() {
        // Arrange
        long carId = 1L;
        doNothing().when(carService).changeOil(eq(carId));

        // Act
        ResponseEntity<String> response = carController.changeOil(carId);

        // Assert
        assertEquals("Oil successfully changed", response.getBody());
        verify(carService, times(1)).changeOil(eq(carId));
    }

    @Test
    void drive_ShouldReturnSuccessMessage() {
        // Arrange
        long carId = 1L;
        doNothing().when(carService).drive(eq(carId));

        // Act
        ResponseEntity<String> response = carController.drive(carId);

        // Assert
        assertEquals("Car successfully driven", response.getBody());
        verify(carService, times(1)).drive(eq(carId));
    }

    @Test
    void printStats_ShouldReturnSuccessMessage() {
        // Arrange
        long carId = 1L;
        doNothing().when(carService).printStats(eq(carId));

        // Act
        ResponseEntity<String> response = carController.printStats(carId);

        // Assert
        assertEquals("Car stats successfully printed", response.getBody());
        verify(carService, times(1)).printStats(eq(carId));
    }
}
