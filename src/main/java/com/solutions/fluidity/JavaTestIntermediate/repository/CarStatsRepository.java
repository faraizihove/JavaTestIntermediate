package com.solutions.fluidity.JavaTestIntermediate.repository;

import com.solutions.fluidity.JavaTestIntermediate.model.CarStats;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarStatsRepository extends JpaRepository<CarStats, Long> {
    List<CarStats> findByCarId(Long carId);
}
