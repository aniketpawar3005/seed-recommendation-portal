package com.sproutlogic.backend.repository;

import com.sproutlogic.backend.entity.Fruit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FruitRepository extends JpaRepository<Fruit, Long> {
    List<Fruit> findBySoilTypeAndSeason(String soilType, String season);
}
