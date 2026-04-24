package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.WeatherDto;
import com.sproutlogic.backend.service.WeatherService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/weather")
@AllArgsConstructor
public class WeatherController {

    private WeatherService service;

    @PostMapping
    public ResponseEntity<WeatherDto> saveWeather(@Valid @RequestBody WeatherDto dto) {
        return new ResponseEntity<>(service.saveWeather(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{location}")
    public ResponseEntity<List<WeatherDto>> getWeatherByLocation(@PathVariable("location") String location) {
        return ResponseEntity.ok(service.getWeatherByLocation(location));
    }

    @GetMapping
    public ResponseEntity<List<WeatherDto>> getAllWeather() {
        return ResponseEntity.ok(service.getAllWeather());
    }

    @GetMapping("/{location}/forecast")
    public ResponseEntity<List<WeatherDto>> getForecast(@PathVariable("location") String location) {
        return ResponseEntity.ok(service.getForecast(location));
    }

    @GetMapping("/{location}/alerts")
    public ResponseEntity<List<String>> getAlerts(@PathVariable("location") String location) {
        return ResponseEntity.ok(service.getAlerts(location));
    }
}
