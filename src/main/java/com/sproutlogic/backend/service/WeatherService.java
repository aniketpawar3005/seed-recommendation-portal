package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.WeatherDto;

import java.util.List;

public interface WeatherService {
    WeatherDto saveWeather(WeatherDto dto);
    List<WeatherDto> getWeatherByLocation(String location);
    List<WeatherDto> getAllWeather();
    List<WeatherDto> getForecast(String location);
    List<String> getAlerts(String location);
}
