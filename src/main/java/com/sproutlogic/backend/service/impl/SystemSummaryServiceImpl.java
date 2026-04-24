package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.SystemSummaryDto;
import com.sproutlogic.backend.repository.*;
import com.sproutlogic.backend.service.SystemSummaryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class SystemSummaryServiceImpl implements SystemSummaryService {

    private final UserRepository userRepository;
    private final CropRepository cropRepository;
    private final SeedRepository seedRepository;
    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;
    private final PulseRepository pulseRepository;
    private final HerbRepository herbRepository;
    private final ForumPostRepository forumPostRepository;
    private final SupportRequestRepository supportRequestRepository;

    @Override
    public SystemSummaryDto getSystemSummary() {
        SystemSummaryDto summary = new SystemSummaryDto();
        summary.setTotalUsers(userRepository.count());
        summary.setTotalCrops(cropRepository.count());
        summary.setTotalSeeds(seedRepository.count());
        summary.setTotalFruits(fruitRepository.count());
        summary.setTotalVegetables(vegetableRepository.count());
        summary.setTotalPulses(pulseRepository.count());
        summary.setTotalHerbs(herbRepository.count());
        summary.setTotalForumPosts(forumPostRepository.count());
        summary.setTotalSupportRequests(supportRequestRepository.count());

        System.out.println("--- System Summary Report ---");
        System.out.println("Users: " + summary.getTotalUsers());
        System.out.println("Crops: " + summary.getTotalCrops());
        System.out.println("Forum Posts: " + summary.getTotalForumPosts());
        System.out.println("-----------------------------");

        return summary;
    }
}
