package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.RecommendationDto;
import com.sproutlogic.backend.entity.*;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.*;
import com.sproutlogic.backend.service.RecommendationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class RecommendationServiceImpl implements RecommendationService {

    private RecommendationRepository recommendationRepository;
    private CropRepository cropRepository;
    private FruitRepository fruitRepository;
    private VegetableRepository vegetableRepository;
    private HerbRepository herbRepository;
    private SeedRepository seedRepository;
    private PulseRepository pulseRepository;
    private UserRepository userRepository;

    @Override
    public RecommendationDto getRecommendation(RecommendationDto requestDto) {
        // 1. Get categorized matches
        String cropsStr = formatMatch(cropRepository.findBySoilTypeAndSeason(requestDto.getSoilType(), requestDto.getSeason())
                .stream().map(Crop::getName).collect(Collectors.toList()));
        
        String fruitsStr = formatMatch(fruitRepository.findBySoilTypeAndSeason(requestDto.getSoilType(), requestDto.getSeason())
                .stream().map(Fruit::getName).collect(Collectors.toList()));

        String vegetablesStr = formatMatch(vegetableRepository.findBySoilTypeAndSeason(requestDto.getSoilType(), requestDto.getSeason())
                .stream().map(Vegetable::getName).collect(Collectors.toList()));

        String herbsStr = formatMatch(herbRepository.findBySoilTypeAndSeason(requestDto.getSoilType(), requestDto.getSeason())
                .stream().map(Herb::getName).collect(Collectors.toList()));

        String seedsStr = formatMatch(seedRepository.findBySoilTypeAndSeason(requestDto.getSoilType(), requestDto.getSeason())
                .stream().map(Seed::getName).collect(Collectors.toList()));

        String pulsesStr = formatMatch(pulseRepository.findBySoilTypeAndSeason(requestDto.getSoilType(), requestDto.getSeason())
                .stream().map(Pulse::getName).collect(Collectors.toList()));

        // 2. Identify User
        User user = null;
        if (requestDto.getUserId() != null) {
            user = userRepository.findById(requestDto.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found: " + requestDto.getUserId()));
        }

        // 3. Create Recommendation Record
        Recommendation rec = new Recommendation();
        rec.setUser(user);
        rec.setSoilType(requestDto.getSoilType());
        rec.setWeather(requestDto.getWeather());
        rec.setSeason(requestDto.getSeason());
        rec.setRecommendedCrops(cropsStr);
        rec.setRecommendedFruits(fruitsStr);
        rec.setRecommendedVegetables(vegetablesStr);
        rec.setRecommendedHerbs(herbsStr);
        rec.setRecommendedSeeds(seedsStr);
        rec.setRecommendedPulses(pulsesStr);
        rec.setCreatedAt(LocalDateTime.now());

        Recommendation saved = recommendationRepository.save(rec);

        return mapToDto(saved);
    }

    private String formatMatch(List<String> names) {
        if (names == null || names.isEmpty()) return "None found for current soil/season";
        return String.join(", ", names);
    }

    @Override
    public List<RecommendationDto> getUserRecommendations(Long userId) {
        return recommendationRepository.findByUserId(userId).stream().map(this::mapToDto).collect(Collectors.toList());
    }

    private RecommendationDto mapToDto(Recommendation rec) {
        Long userId = rec.getUser() != null ? rec.getUser().getId() : null;
        RecommendationDto dto = new RecommendationDto();
        dto.setId(rec.getId());
        dto.setUserId(userId);
        dto.setSoilType(rec.getSoilType());
        dto.setWeather(rec.getWeather());
        dto.setSeason(rec.getSeason());
        dto.setRecommendedCrops(rec.getRecommendedCrops());
        dto.setRecommendedFruits(rec.getRecommendedFruits());
        dto.setRecommendedVegetables(rec.getRecommendedVegetables());
        dto.setRecommendedHerbs(rec.getRecommendedHerbs());
        dto.setRecommendedSeeds(rec.getRecommendedSeeds());
        dto.setRecommendedPulses(rec.getRecommendedPulses());
        dto.setCreatedAt(rec.getCreatedAt());
        return dto;
    }
}
