package com.sproutlogic.backend.repository;

import com.sproutlogic.backend.entity.Vegetable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VegetableRepository extends JpaRepository<Vegetable, Long> {
    List<Vegetable> findBySoilTypeAndSeason(String soilType, String season);
}
