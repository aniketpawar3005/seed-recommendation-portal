package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.RecommendationDto;
import com.sproutlogic.backend.service.RecommendationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/recommendations")
@AllArgsConstructor
public class RecommendationController {

    private RecommendationService recommendationService;

    @PostMapping
    public ResponseEntity<RecommendationDto> getRecommendation(@Valid @RequestBody RecommendationDto dto) {
        return new ResponseEntity<>(recommendationService.getRecommendation(dto), HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RecommendationDto>> getUserRecommendations(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(recommendationService.getUserRecommendations(userId));
    }
}
