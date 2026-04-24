package com.sproutlogic.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SystemSummaryDto {
    private long totalUsers;
    private long totalCrops;
    private long totalSeeds;
    private long totalFruits;
    private long totalVegetables;
    private long totalPulses;
    private long totalHerbs;
    private long totalForumPosts;
    private long totalSupportRequests;
}
