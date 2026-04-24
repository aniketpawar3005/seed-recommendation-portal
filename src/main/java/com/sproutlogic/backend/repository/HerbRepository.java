package com.sproutlogic.backend.repository;

import com.sproutlogic.backend.entity.Herb;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HerbRepository extends JpaRepository<Herb, Long> {
    List<Herb> findBySoilTypeAndSeason(String soilType, String season);
}
