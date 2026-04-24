package com.sproutlogic.backend.repository;

import com.sproutlogic.backend.entity.Seed;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeedRepository extends JpaRepository<Seed, Long> {
    List<Seed> findBySoilTypeAndSeason(String soilType, String season);
}
