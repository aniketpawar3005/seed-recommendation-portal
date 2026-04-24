-- ============================================================
-- Agriguide Database Seed Data (Refactored v5.0)
-- Optimized for Admin & Farmer Ecosystem
-- ============================================================

-- USERS (Simplified: Admin and Farmers Only)
INSERT IGNORE INTO users (name, email, password, phone, role) VALUES
('Principal Admin',  'admin@agriguide.com',  'admin123',  '9000000001', 'ADMIN'),
('Ravi Kumar',      'ravi@farm.com',        'farmer123', '9111111111', 'FARMER'),
('Priya Singh',     'priya@farm.com',       'farmer123', '9222222222', 'FARMER'),
('Amit Patel',      'amit@farm.com',        'farmer123', '9333333333', 'FARMER');

-- CROPS (10 Items - Technical Insight Schema)
INSERT IGNORE INTO crops (name, season, soil_type, duration, weather_conditions, water_requirements, fertilizer_recommendations, yield_expectations, diseases_and_prevention, description) VALUES
('Basmati Rice (Pusa-1121)', 'Kharif', 'Alluvial', '120 Days', 'High Rainfall', 'Requires standing water (5-10cm) during transplanting. Total irrigation: 1200-1500mm.', 'NPK ratio 120:60:40 kg/ha. Zinc sulfate application recommended.', '4.5 - 5.5 t/ha.', 'Susceptible to Blast. Use Tricyclazole.', 'Premium long-grain aromatic rice.'),
('Durum Wheat (HI-8498)', 'Rabi', 'Loamy', '130 Days', 'Cool Climate', '4-6 critical irrigations at CRI and flowering stages.', 'Apply 150kg N, 60kg P, 40kg K per hectare.', '5.0 - 6.5 t/ha.', 'Yellow Rust risk. Use Propiconazole.', 'High-protein amber durum wheat.'),
('Yellow Corn (Hybrid F1)', 'Zaid', 'Sandy', '90 Days', 'Warm Climate', 'Moderate watering every 7-10 days.', 'Heavy feeder: 180:80:60 NPK.', '8.0 - 10.0 t/ha.', 'Stem Borers. Deploy pheromone traps.', 'Short-duration summer hybrid.'),
('CO-86032 Sugarcane', 'Perennial', 'Black', '365 Days', 'Tropical Climate', 'Total water requirement: 2000-2500mm.', '250kg N, 100kg P, 125kg K.', '100 - 120 t/ha.', 'Red Rot. Use disease-free setts.', 'Popular high-sucrose variety.'),
('BT Cotton (BG-II)', 'Kharif', 'Black', '180 Days', 'Hot Climate', 'Deep watering during boll development.', '120:60:60 NPK.', '2.5 - 3.5 t/ha.', 'Para-wilt. Proper drainage required.', 'Genetically modified long-staple cotton.'),
('Millet (Pearl)', 'Kharif', 'Sandy', '85 Days', 'Arid Climate', 'Minimal (200-300mm). Highly drought tolerant.', '40:20:20 NPK.', '2.0 - 3.0 t/ha.', 'Downy Mildew. Seed treatment with Metalaxyl.', 'Nutrient-dense climate-resilient crop.'),
('Soybean (JS-335)', 'Kharif', 'Loamy', '100 Days', 'Monsoon Climate', 'Critical at flowering and pod filling.', '20:60:40 NPK + Sulfur.', '2.5 - 3.0 t/ha.', 'Girdle Beetle. Use Thiacloprid.', 'High protein and oil content bean.'),
('Mustard (Pusa Bold)', 'Rabi', 'Loamy', '110 Days', 'Cold/Dry', '2 irrigations (pre-bloom and pod filling).', '80:40:40 NPK.', '1.5 - 2.0 t/ha.', 'Aphids. Use organic Neem sprays.', 'Major oilseed for winter cultivation.'),
('Groundnut (G-2)', 'Zaid', 'Sandy', '105 Days', 'Warm/Humid', 'Maintain moisture during pegging stage.', '25:50:50 NPK + Gypsum.', '2.5 - 3.5 t/ha.', 'Tikka Disease. Use Carbendazim.', 'Protein-rich legume for oil and food.'),
('Jute (C-154)', 'Kharif', 'Alluvial', '140 Days', 'Hot/Humid', 'High rainfall required for fiber quality.', '60:30:30 NPK.', '2.5 - 3.5 t/ha.', 'Stem Rot. Proper crop rotation.', 'Golden fiber used in textile industry.');

-- SEEDS (10 Items)
INSERT IGNORE INTO seeds (name, soil_type, season, duration, description, farming_tips) VALUES
('Pioneer 3302 Hybrid Corn', 'Sandy', 'Zaid', '110 Days', 'High-vigor hybrid seed.', 'Plant at 2-inch depth.'),
('Mahyco MH-26 Paddy', 'Clay', 'Kharif', '125 Days', 'Drought-resistant short-grain.', 'Pre-soak seeds for 24h.'),
('JK Seeds 1947 Wheat', 'Loamy', 'Rabi', '135 Days', 'Certified high-yield wheat.', 'Use seed drill for uniform spacing.'),
('Prabhat Hybrid Bajra', 'Sandy', 'Kharif', '80 Days', 'Excellent for semi-arid zones.', 'Apply FYM before sowing.'),
('Nuziveedu Mallika Cotton', 'Black', 'Kharif', '165 Days', 'Long-staple Bt hybrid cotton.', 'Maintain 90x60cm spacing.'),
('VNR Bioseed Tomato', 'Sandy', 'Perennial', '70 Days', 'Disease-resistant hybrid tomato.', 'Nursery bed preparation critical.'),
('Syngenta NK-6240 Corn', 'Alluvial', 'Kharif', '95 Days', 'High starch content hybrid.', 'Avoid water stress during silking.'),
('Indo-American Cauliflower', 'Loamy', 'Rabi', '100 Days', 'Snow-white compact curd seeds.', 'Keep soil moist but not soggy.'),
('Kaveri K-50 Paddy', 'Laterite', 'Kharif', '130 Days', 'Mid-fine grain aromatic rice.', 'Use SRI method for 20% more yield.'),
('Seminis Hybrid Cabbage', 'Clay', 'Rabi', '90 Days', 'Heat tolerant compact cabbage.', 'Transplant 30-day old seedlings.');

-- FRUITS (10 Items)
INSERT IGNORE INTO fruits (name, soil_type, season, duration, description, farming_tips) VALUES
('Alphonso Mango', 'Laterite', 'Zaid', '120 Days', 'King of Mangoes, rich aroma.', 'Prune annually after harvest.'),
('Red Delicious Apple', 'Loamy', 'Zaid', '150 Days', 'Grade A desert apple.', 'Monitor for Scab regularly.'),
('Cavendish Banana', 'Alluvial', 'Perennial', '12 Months', 'High-yield commercial variety.', 'Heavily mulch with organic matter.'),
('Tahiti Lemon', 'Sandy', 'Perennial', '180 Days (Bloom to Peak)', 'Seedless, juicy lime variety.', 'Apply Nitrogen in splits every 3 months.'),
('Shahi Litchi', 'Alluvial', 'Zaid', '110 Days', 'Sweet, juicy pulp with small seed.', 'Prevent fruit cracking with Borax.'),
('Nagpur Orange', 'Black', 'Rabi', '240 Days', 'Famous loose-jacketed citrus.', 'Balanced irrigation is key.'),
('Papaya (Taiwan 786)', 'Loamy', 'Perennial', '9 Months', 'Red-fleshed sweet hybrid.', 'Avoid waterlogging at all costs.'),
('Grapes (Thompson Seedless)', 'Sandy', 'Zaid', '150 Days', 'Premium table grape variety.', 'Drip irrigation ensures berry size.'),
('Guava (L-49)', 'Alluvial', 'Perennial', '140 Days', 'Round, white-fleshed sweet guava.', 'Perform annual bending of branches.'),
('Pineapple (Giant Kew)', 'Laterite', 'Perennial', '18 Months', 'Large-fruited canning variety.', 'Plant in double rows for support.');

-- VEGETABLES (10 Items)
INSERT IGNORE INTO vegetables (name, soil_type, season, duration, description, farming_tips) VALUES
('Hybrid Roma Tomato', 'Sandy', 'Perennial', '75 Days', 'Thick-walled processing tomato.', 'Stake plants for better airflow.'),
('Bell Capsicum (Green)', 'Loamy', 'Rabi', '90 Days', 'Crunchy bell peppers.', 'Grow under shade in peak summer.'),
('Hybrid Red Onion', 'Loamy', 'Rabi', '115 Days', 'Deep red pungent bulbs.', 'Cure in shade after harvest.'),
('Hybrid Cauliflower', 'Loamy', 'Rabi', '100 Days', 'Large white compact heads.', 'Blanching protects curd color.'),
('Green Chili (Teja)', 'Sandy', 'Kharif', '120 Days', 'Extremely pungent hot chili.', 'Apply potash for shiny skin.'),
('Carrot (Pusa Kesar)', 'Sandy', 'Rabi', '90 Days', 'Rich in carotene, sweet roots.', 'Deep plough field for long roots.'),
('Brinjal (Black Beauty)', 'Black', 'Perennial', '110 Days', 'Large oval deep purple fruit.', 'Watch for shoot and fruit borer.'),
('Okra (Arka Anamika)', 'Sandy', 'Zaid', '60 Days', 'Green, tender, spineless pods.', 'Pick every 2 days for tenderness.'),
('Cabbage (Pride of India)', 'Clay', 'Rabi', '90 Days', 'Round firm compact heads.', 'Avoid high Nitrogen after heading.'),
('Cucumber (Japanese Long)', 'Sandy', 'Zaid', '55 Days', 'Crisp, seedless salad variety.', 'Trellis support improves quality.');

-- PULSES (10 Items)
INSERT IGNORE INTO pulses (name, soil_type, season, duration, description, farming_tips) VALUES
('Premium Toor Dal', 'Black', 'Kharif', '180 Days', 'High protein pigeon pea.', 'Inoculate with Rhizobium culture.'),
('Golden Moong Dal', 'Sandy', 'Zaid', '65 Days', 'Nitrogen-fixing green gram.', 'Harvest when 80% pods turn black.'),
('Chana (Gram)', 'Loamy', 'Rabi', '120 Days', 'High-yield chickpeas.', 'Nipping improves branching/yield.'),
('Urad Dal (Black)', 'Clay', 'Kharif', '95 Days', 'Nutrient-dense black gram.', 'Apply Sulfur for better protein.'),
('Masoor (Lentil)', 'Alluvial', 'Rabi', '110 Days', 'Quick-cook red lentils.', 'Avoid irrigation during flowering.'),
('Rajma (Kidney Bean)', 'Loamy', 'Rabi', '100 Days', 'High mountain variety.', 'Heavy feeder: requires 100kg N/ha.'),
('Cowpea (Lobia)', 'Sandy', 'Kharif', '85 Days', 'Drought-tolerant fodder legume.', 'Can be used as green manure.'),
('Green Pea (Arkel)', 'Loamy', 'Rabi', '65 Days', 'Early maturing sweet peas.', 'Treat seeds with fungicides.'),
('Soybean (Black)', 'Black', 'Kharif', '110 Days', 'High oil and iron content.', 'Maintain high soil organic matter.'),
('Moth Bean', 'Sandy', 'Kharif', '90 Days', 'Extreme drought tolerance pulse.', 'Suited for Rajasthan/Haryana belts.');

-- HERBS (10 Items)
INSERT IGNORE INTO herbs (name, soil_type, season, duration, description, farming_tips) VALUES
('Salem Turmeric', 'Clay', 'Perennial', '9 Months', 'High curcumin medicinal variety.', 'Use broad-bed and furrow method.'),
('Ashwagandha (KSM-66)', 'Sandy', 'Kharif', '160 Days', 'Potent adaptogenic medicinal herb.', 'Harvest when leaves turn yellow.'),
('Tulsi (Holy Basil)', 'Loamy', 'Perennial', '120 Days (First Harvest)', 'Aromatic medicinal holy basil.', 'Prune flower spikes for more leaf.'),
('Ginger (Himachal)', 'Sandy', 'Perennial', '8 Months', 'Pungent fibrous ginger variety.', 'Plant on raised beds for drainage.'),
('Aloe Vera (Barbadensis)', 'Sandy', 'Perennial', '12 Months', 'Medicinal gel-rich succulent.', 'Allow soil to dry between watering.'),
('Lemongrass', 'Sandy', 'Perennial', '90 Days (First Cut)', 'Essential oil rich aromatic grass.', 'Harvest at least 4 times a year.'),
('Peppermint', 'Loamy', 'Zaid', '100 Days', 'Menthol-rich aromatic herb.', 'Keep soil consistently moist.'),
('Stevia (Sweet Leaf)', 'Loamy', 'Perennial', '120 Days', 'Natural calorie-free sweetener.', 'High sensitivity to saline soil.'),
('Rosemary', 'Sandy', 'Perennial', 'Annual (Growth Cycle)', 'Aromatic culinary Mediterranean herb.', 'Requires full sun and alkaline soil.'),
('Fenugreek (Kasuri)', 'Loamy', 'Rabi', '35 Days (Leaf)', 'Highly aromatic culinary herb.', 'Cut leaves every 15 days.');

-- FORUM POSTS (Technical Agricultural Focus)
INSERT IGNORE INTO forum_posts (title, content, created_at, author_id) VALUES
('Impact of Microsprinklers on Turmeric Rhizome Yield', 'Our recent field tests in Erode show a 15% increase in curcumin content and 20% water saving using microsprinklers.', NOW() - INTERVAL 5 HOUR, 2),
('Preventing Yellow Rust in PBW-343 Wheat', 'The regional alert indicates high probability of stripe rust. Suggesting preventive spray of Tebuconazole.', NOW() - INTERVAL 12 HOUR, 3),
('Drip Irrigation Subsidy 2026', 'New government scheme launched for subsidizing drip systems by 60% for small-scale farmers.', NOW() - INTERVAL 1 DAY, 1),
('Optimal Sowing Depth for Hybrid Corn', 'Research shows that a constant 5cm depth improves germination uniformity by 18% in sandy loam.', NOW() - INTERVAL 2 DAY, 2);
