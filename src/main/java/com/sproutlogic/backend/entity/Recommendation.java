package com.sproutlogic.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "recommendations")
public class Recommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String soilType;
    private String weather;
    private String season;

    @Column(columnDefinition = "TEXT")
    private String recommendedCrops;

    @Column(columnDefinition = "TEXT")
    private String recommendedFruits;

    @Column(columnDefinition = "TEXT")
    private String recommendedVegetables;

    @Column(columnDefinition = "TEXT")
    private String recommendedHerbs;

    @Column(columnDefinition = "TEXT")
    private String recommendedSeeds;

    @Column(columnDefinition = "TEXT")
    private String recommendedPulses;

    private LocalDateTime createdAt;
}
