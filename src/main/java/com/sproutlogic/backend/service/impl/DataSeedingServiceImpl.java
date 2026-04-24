package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.entity.Crop;
import com.sproutlogic.backend.entity.ForumPost;
import com.sproutlogic.backend.entity.User;
import com.sproutlogic.backend.repository.*;
import com.sproutlogic.backend.service.DataSeedingService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class DataSeedingServiceImpl implements DataSeedingService {

    private final UserRepository userRepository;
    private final CropRepository cropRepository;
    private final ForumPostRepository forumPostRepository;
    private final SeedRepository seedRepository;
    private final FruitRepository fruitRepository;
    private final VegetableRepository vegetableRepository;
    private final PulseRepository pulseRepository;
    private final HerbRepository herbRepository;

    @Override
    public boolean isDataPresent() {
        return userRepository.count() > 0;
    }

    @Override
    @Transactional
    public void seedSystemData() {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setName("Principal Admin");
            admin.setEmail("admin@agriguide.com");
            admin.setPassword("admin123");
            admin.setPhone("9000000001");
            admin.setRole("ADMIN");
            userRepository.save(admin);

            User ravi = new User();
            ravi.setName("Ravi Kumar");
            ravi.setEmail("ravi@farm.com");
            ravi.setPassword("farmer123");
            ravi.setPhone("9111111111");
            ravi.setRole("FARMER");
            userRepository.save(ravi);
        }

        if (cropRepository.count() == 0) {
            Crop rice = new Crop();
            rice.setName("Basmati Rice (Pusa-1121)");
            rice.setSeason("Kharif");
            rice.setSoilType("Alluvial");
            rice.setDuration("120 Days");
            rice.setWeatherConditions("High Rainfall");
            rice.setWaterRequirements("Standing water (5-10cm).");
            rice.setFertilizerRecommendations("NPK 120:60:40 kg/ha.");
            rice.setYieldExpectations("4.5 - 5.5 t/ha.");
            rice.setDiseasesAndPrevention("Blast (use Tricyclazole).");
            rice.setDescription("Premium aromatic rice.");
            cropRepository.save(rice);

            Crop wheat = new Crop();
            wheat.setName("Durum Wheat (HI-8498)");
            wheat.setSeason("Rabi");
            wheat.setSoilType("Loamy");
            wheat.setDuration("130 Days");
            wheat.setWeatherConditions("Cool Climate");
            wheat.setWaterRequirements("4-6 irrigations.");
            wheat.setFertilizerRecommendations("150kg N, 60kg P.");
            wheat.setYieldExpectations("5.0 - 6.5 t/ha.");
            wheat.setDiseasesAndPrevention("Yellow Rust.");
            wheat.setDescription("High-protein durum wheat.");
            cropRepository.save(wheat);
        }

        if (forumPostRepository.count() == 0) {
            User author = userRepository.findAll().get(0);
            ForumPost post = new ForumPost();
            post.setTitle("Initial System Seed");
            post.setContent("This data was manually seeded to initialize the platform correctly.");
            post.setCreatedAt(LocalDateTime.now());
            post.setAuthor(author);
            forumPostRepository.save(post);
        }

        System.out.println("Manual Seeding Complete: Baseline data injected.");
    }
}
