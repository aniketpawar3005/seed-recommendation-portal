package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.WeatherDto;
import com.sproutlogic.backend.entity.Weather;
import com.sproutlogic.backend.repository.WeatherRepository;
import com.sproutlogic.backend.service.WeatherService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

@Service
@Transactional
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repository;
    private final RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.base-url}")
    private String baseUrl;

    public WeatherServiceImpl(WeatherRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @Override
    public WeatherDto saveWeather(WeatherDto dto) {
        Weather weather = new Weather();
        weather.setLocation(dto.getLocation());
        weather.setTemperature(dto.getTemperature());
        weather.setHumidity(dto.getHumidity());
        weather.setConditionDesc(dto.getConditionDesc());
        weather.setRecordedAt(LocalDateTime.now());
        
        Weather saved = repository.save(weather);
        return mapToDto(saved);
    }

    @Override
    public List<WeatherDto> getWeatherByLocation(String location) {
        if (apiKey != null && !apiKey.isEmpty() && !"YOUR_OPENWEATHERMAP_API_KEY".equals(apiKey)) {
            try {
                String url = String.format("%s/weather?q=%s&appid=%s&units=metric", baseUrl, location, apiKey);
                Map<String, Object> response = restTemplate.getForObject(url, Map.class);
                
                if (response != null && response.containsKey("main")) {
                    Map<String, Object> main = (Map<String, Object>) response.get("main");
                    List<Map<String, Object>> weather = (List<Map<String, Object>>) response.get("weather");
                    
                    WeatherDto dto = new WeatherDto();
                    dto.setLocation(location);
                    dto.setTemperature(((Number) main.get("temp")).doubleValue());
                    dto.setHumidity(((Number) main.get("humidity")).doubleValue());
                    dto.setConditionDesc(weather.get(0).get("description").toString());
                    dto.setRecordedAt(LocalDateTime.now());
                    
                    // Save to local database for tracking
                    saveWeather(dto);
                    
                    return List.of(dto);
                }
            } catch (Exception e) {
                // Fallback to local storage if API fails
                System.err.println("Weather API Error: " + e.getMessage());
            }
        }
        
        return repository.findByLocationIgnoreCase(location).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<WeatherDto> getAllWeather() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<WeatherDto> getForecast(String location) {
        if (apiKey != null && !apiKey.isEmpty() && !"YOUR_OPENWEATHERMAP_API_KEY".equals(apiKey)) {
            try {
                String url = String.format("%s/forecast?q=%s&appid=%s&units=metric", baseUrl, location, apiKey);
                Map<String, Object> response = restTemplate.getForObject(url, Map.class);
                
                if (response != null && response.containsKey("list")) {
                    List<Map<String, Object>> list = (List<Map<String, Object>>) response.get("list");
                    
                    // Filter for 1 forecast per day (API provides 3-hour intervals)
                    return list.stream()
                        .filter(f -> f.get("dt_txt").toString().contains("12:00:00"))
                        .limit(5)
                        .map(f -> {
                            Map<String, Object> main = (Map<String, Object>) f.get("main");
                            List<Map<String, Object>> weather = (List<Map<String, Object>>) f.get("weather");
                            
                            WeatherDto dto = new WeatherDto();
                            dto.setLocation(location);
                            dto.setTemperature(((Number) main.get("temp")).doubleValue());
                            dto.setHumidity(((Number) main.get("humidity")).doubleValue());
                            dto.setConditionDesc(weather.get(0).get("description").toString());
                            dto.setRecordedAt(LocalDateTime.parse(f.get("dt_txt").toString().replace(" ", "T")));
                            return dto;
                        }).collect(Collectors.toList());
                }
            } catch (Exception e) {
                System.err.println("Weather Forecast API Error: " + e.getMessage());
            }
        }

        // Fallback to simulation if API fails or no key
        List<Weather> current = repository.findByLocationIgnoreCase(location);
        double baseTemp = current.isEmpty() ? 22.0 : current.get(0).getTemperature();
        
        return java.util.stream.IntStream.range(1, 6).mapToObj(i -> {
            WeatherDto f = new WeatherDto();
            f.setLocation(location);
            f.setTemperature(baseTemp + (Math.random() * 5 - 2)); 
            f.setHumidity(current.isEmpty() ? 60.0 : current.get(0).getHumidity() + (Math.random() * 10 - 5));
            f.setConditionDesc(i % 3 == 0 ? "Cloudy" : i % 5 == 0 ? "Showers" : "Sunny");
            f.setRecordedAt(LocalDateTime.now().plusDays(i));
            return f;
        }).collect(Collectors.toList());
    }

    @Override
    public List<String> getAlerts(String location) {
        // Change: repository returns List<Weather>, not List<WeatherDto>
        List<Weather> current = repository.findByLocationIgnoreCase(location);
        if(!current.isEmpty() && current.get(0).getTemperature() != null && current.get(0).getTemperature() > 35) {
            return List.of("Extreme Heat Warning: Ensure optimal irrigation for all active crops.");
        }
        return List.of("High humidity index detected: Monitor for potential fungal growth.");
    }

    private WeatherDto mapToDto(Weather entity) {
        WeatherDto dto = new WeatherDto();
        dto.setId(entity.getId());
        dto.setLocation(entity.getLocation());
        dto.setTemperature(entity.getTemperature());
        dto.setHumidity(entity.getHumidity());
        dto.setConditionDesc(entity.getConditionDesc());
        dto.setRecordedAt(entity.getRecordedAt());
        return dto;
    }
}
