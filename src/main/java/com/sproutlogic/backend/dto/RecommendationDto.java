package com.sproutlogic.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationDto {
    private Long id;
    private Long userId;

    @NotBlank(message = "Soil type is required")
    private String soilType;

    @NotBlank(message = "Weather is required")
    private String weather;

    @NotBlank(message = "Season is required")
    private String season;

    private String recommendedCrops;
    private String recommendedFruits;
    private String recommendedVegetables;
    private String recommendedHerbs;
    private String recommendedSeeds;
    private String recommendedPulses;

    private LocalDateTime createdAt;
}
