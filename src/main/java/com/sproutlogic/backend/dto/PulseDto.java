package com.sproutlogic.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PulseDto {
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    private String soilType;

    private String season;

    private String duration;

    private String description;

    private String farmingTips;

    private String imageUrl;
}

