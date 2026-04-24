package com.sproutlogic.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "crops")
public class Crop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String soilType;

    @Column(nullable = false)
    private String weatherConditions;

    @Column(nullable = false)
    private String season; // e.g., Kharif, Rabi, Zaid

    @Column(nullable = false)
    private String duration; // e.g., 90-120 days

    @Column(columnDefinition = "TEXT")
    private String waterRequirements;

    @Column(columnDefinition = "TEXT")
    private String fertilizerRecommendations;

    @Column(columnDefinition = "TEXT")
    private String yieldExpectations;

    @Column(columnDefinition = "TEXT")
    private String diseasesAndPrevention;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = true)
    private String imageUrl;
}

