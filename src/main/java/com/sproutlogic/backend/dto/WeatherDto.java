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
public class WeatherDto {
    private Long id;

    @NotBlank(message = "Location is required")
    private String location;

    private Double temperature;
    private Double humidity;
    private String conditionDesc;
    private LocalDateTime recordedAt;
}
