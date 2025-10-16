package com.solutions.fluidity.JavaTestIntermediate.service;

import com.solutions.fluidity.JavaTestIntermediate.model.CarStats;

import java.util.List;

public interface CarStatsService {
    void createStatEntry(CarStats carStats);
    List<CarStats> getCarStats(long carId);
}
