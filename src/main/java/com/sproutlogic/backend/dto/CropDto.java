package com.sproutlogic.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CropDto {
    private Long id;

    @NotBlank(message = "Crop name is required")
    private String name;

    @NotBlank(message = "Soil type is required")
    private String soilType;

    @NotBlank(message = "Weather conditions are required")
    private String weatherConditions;

    @NotBlank(message = "Season is required")
    private String season;

    @NotBlank(message = "Duration is required")
    private String duration;

    private String waterRequirements;

    private String fertilizerRecommendations;

    private String yieldExpectations;

    private String diseasesAndPrevention;

    private String description;

    private String imageUrl;
}

