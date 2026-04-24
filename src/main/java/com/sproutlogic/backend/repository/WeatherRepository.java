package com.sproutlogic.backend.repository;

import com.sproutlogic.backend.entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WeatherRepository extends JpaRepository<Weather, Long> {
    List<Weather> findByLocationIgnoreCase(String location);
}
