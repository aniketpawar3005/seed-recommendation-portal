package com.sproutlogic.backend.repository;

import com.sproutlogic.backend.entity.Pulse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PulseRepository extends JpaRepository<Pulse, Long> {
    List<Pulse> findBySoilTypeAndSeason(String soilType, String season);
}
