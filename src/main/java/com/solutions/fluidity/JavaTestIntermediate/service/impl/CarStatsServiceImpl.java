package com.solutions.fluidity.JavaTestIntermediate.service.impl;

import com.solutions.fluidity.JavaTestIntermediate.model.CarStats;
import com.solutions.fluidity.JavaTestIntermediate.repository.CarStatsRepository;
import com.solutions.fluidity.JavaTestIntermediate.service.CarStatsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarStatsServiceImpl implements CarStatsService {
    private final CarStatsRepository carStatsRepository;

    public CarStatsServiceImpl(CarStatsRepository carStatsRepository) {
        this.carStatsRepository = carStatsRepository;
    }

    @Override
    public void createStatEntry(CarStats carStats) {
        carStatsRepository.save(carStats);
    }

    @Override
    public List<CarStats> getCarStats(long carId) {
        return carStatsRepository.findByCarId(carId);
    }
}
