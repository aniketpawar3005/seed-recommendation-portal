package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.RecommendationDto;

import java.util.List;

public interface RecommendationService {
    RecommendationDto getRecommendation(RecommendationDto requestDto);
    List<RecommendationDto> getUserRecommendations(Long userId);
}
