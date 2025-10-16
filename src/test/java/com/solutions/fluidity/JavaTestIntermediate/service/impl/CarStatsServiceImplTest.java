package com.solutions.fluidity.JavaTestIntermediate.service.impl;

import com.solutions.fluidity.JavaTestIntermediate.model.Car;
import com.solutions.fluidity.JavaTestIntermediate.model.CarStats;
import com.solutions.fluidity.JavaTestIntermediate.repository.CarStatsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarStatsServiceImplTest {

    @Mock
    private CarStatsRepository carStatsRepository;

    @InjectMocks
    private CarStatsServiceImpl carStatsService;

    private Car testCar;
    private CarStats testCarStats;

    @BeforeEach
    void setUp() {
        // Setup test data
        testCar = new Car();
        testCar.setId(1L);

        testCarStats = new CarStats();
        testCarStats.setId(1L);
        testCarStats.setCar(testCar);
        testCarStats.setStats("DROVE");
    }

    @Test
    void createStatEntry_ShouldSaveCarStats() {
        // Arrange
        when(carStatsRepository.save(any(CarStats.class))).thenReturn(testCarStats);
        
        // Act
        carStatsService.createStatEntry(testCarStats);
        
        // Assert
        verify(carStatsRepository, times(1)).save(testCarStats);
        
        // Verify the saved stats using ArgumentCaptor
        ArgumentCaptor<CarStats> carStatsCaptor = ArgumentCaptor.forClass(CarStats.class);
        verify(carStatsRepository).save(carStatsCaptor.capture());
        CarStats savedCarStats = carStatsCaptor.getValue();
        
        assertNotNull(savedCarStats);
        assertEquals(testCarStats.getCar(), savedCarStats.getCar());
        assertEquals(testCarStats.getStats(), savedCarStats.getStats());
    }

    @Test
    void getCarStats_ShouldReturnListOfCarStats() {
        // Arrange
        List<CarStats> expectedStats = Arrays.asList(
            testCarStats,
            new CarStats(2L, "FILLED_UP_PETROL", testCar),
            new CarStats(3L,"CHANGED_OIL", testCar)
        );
        
        when(carStatsRepository.findByCarId(1L)).thenReturn(expectedStats);
        
        // Act
        List<CarStats> result = carStatsService.getCarStats(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals(expectedStats, result);
        verify(carStatsRepository, times(1)).findByCarId(1L);
    }

    @Test
    void getCarStats_WhenNoStatsExist_ShouldReturnEmptyList() {
        // Arrange
        when(carStatsRepository.findByCarId(999L)).thenReturn(List.of());
        
        // Act
        List<CarStats> result = carStatsService.getCarStats(999L);
        
        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(carStatsRepository, times(1)).findByCarId(999L);
    }
}
