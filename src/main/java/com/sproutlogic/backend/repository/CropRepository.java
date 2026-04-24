package com.sproutlogic.backend.repository;

import com.sproutlogic.backend.entity.Crop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CropRepository extends JpaRepository<Crop, Long> {
    List<Crop> findBySoilTypeAndSeason(String soilType, String season);
}
