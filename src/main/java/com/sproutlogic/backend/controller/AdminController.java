package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.*;
import com.sproutlogic.backend.service.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/admin")
@AllArgsConstructor
public class AdminController {

    private UserService userService;
    private CropService cropService;
    private SeedService seedService;
    private FruitService fruitService;
    private VegetableService vegetableService;
    private PulseService pulseService;
    private HerbService herbService;
    private ForumService forumService;
    private SupportRequestService supportRequestService;
    private SystemSummaryService systemSummaryService;
    private DataSeedingService dataSeedingService;

    // --- SYSTEM OPERATIONS ---
    @PostMapping("/seed")
    public ResponseEntity<String> seedDatabase() {
        dataSeedingService.seedSystemData();
        return ResponseEntity.ok("Database seeded successfully with baseline agricultural data.");
    }

    // --- SUMMARY ---
    @GetMapping("/summary")
    public ResponseEntity<SystemSummaryDto> getSystemSummary() {
        return ResponseEntity.ok(systemSummaryService.getSystemSummary());
    }

    // --- USERS ---
    @GetMapping("/users")
    public ResponseEntity<PageResponseDto<UserDto>> getAllUsers(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(userService.getAllUsers(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/users")
    public ResponseEntity<UserDto> addUser(@Valid @RequestBody UserDto dto) {
        return new ResponseEntity<>(userService.registerUser(dto), HttpStatus.CREATED);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable("id") Long id, @Valid @RequestBody UserDto dto) {
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    // --- CROPS ---
    @GetMapping("/crops")
    public ResponseEntity<PageResponseDto<CropDto>> getAllCrops(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(cropService.getAllCrops(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/crops")
    public ResponseEntity<CropDto> addCrop(@Valid @RequestBody CropDto dto) {
        return new ResponseEntity<>(cropService.createCrop(dto), HttpStatus.CREATED);
    }

    @PutMapping("/crops/{id}")
    public ResponseEntity<CropDto> updateCrop(@PathVariable("id") Long id, @Valid @RequestBody CropDto dto) {
        return ResponseEntity.ok(cropService.updateCrop(id, dto));
    }

    @DeleteMapping("/crops/{id}")
    public ResponseEntity<String> deleteCrop(@PathVariable("id") Long id) {
        cropService.deleteCrop(id);
        return ResponseEntity.ok("Crop deleted successfully");
    }

    // --- MARKETPLACE: SEEDS ---
    @GetMapping("/marketplace/seeds")
    public ResponseEntity<PageResponseDto<SeedDto>> getAllSeeds(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(seedService.getAll(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/marketplace/seeds")
    public ResponseEntity<SeedDto> addSeed(@Valid @RequestBody SeedDto dto) {
        return new ResponseEntity<>(seedService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/marketplace/seeds/{id}")
    public ResponseEntity<SeedDto> updateSeed(@PathVariable("id") Long id, @Valid @RequestBody SeedDto dto) {
        return ResponseEntity.ok(seedService.update(id, dto));
    }

    @DeleteMapping("/marketplace/seeds/{id}")
    public ResponseEntity<String> deleteSeed(@PathVariable("id") Long id) {
        seedService.delete(id);
        return ResponseEntity.ok("Seed deleted successfully");
    }

    // --- MARKETPLACE: FRUITS ---
    @GetMapping("/marketplace/fruits")
    public ResponseEntity<PageResponseDto<FruitDto>> getAllFruits(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(fruitService.getAll(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/marketplace/fruits")
    public ResponseEntity<FruitDto> addFruit(@Valid @RequestBody FruitDto dto) {
        return new ResponseEntity<>(fruitService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/marketplace/fruits/{id}")
    public ResponseEntity<FruitDto> updateFruit(@PathVariable("id") Long id, @Valid @RequestBody FruitDto dto) {
        return ResponseEntity.ok(fruitService.update(id, dto));
    }

    @DeleteMapping("/marketplace/fruits/{id}")
    public ResponseEntity<String> deleteFruit(@PathVariable("id") Long id) {
        fruitService.delete(id);
        return ResponseEntity.ok("Fruit deleted successfully");
    }

    // --- MARKETPLACE: VEGETABLES ---
    @GetMapping("/marketplace/vegetables")
    public ResponseEntity<PageResponseDto<VegetableDto>> getAllVegetables(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(vegetableService.getAll(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/marketplace/vegetables")
    public ResponseEntity<VegetableDto> addVegetable(@Valid @RequestBody VegetableDto dto) {
        return new ResponseEntity<>(vegetableService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/marketplace/vegetables/{id}")
    public ResponseEntity<VegetableDto> updateVegetable(@PathVariable("id") Long id,
            @Valid @RequestBody VegetableDto dto) {
        return ResponseEntity.ok(vegetableService.update(id, dto));
    }

    @DeleteMapping("/marketplace/vegetables/{id}")
    public ResponseEntity<String> deleteVegetable(@PathVariable("id") Long id) {
        vegetableService.delete(id);
        return ResponseEntity.ok("Vegetable deleted successfully");
    }

    // --- MARKETPLACE: PULSES ---
    @GetMapping("/marketplace/pulses")
    public ResponseEntity<PageResponseDto<PulseDto>> getAllPulses(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(pulseService.getAll(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/marketplace/pulses")
    public ResponseEntity<PulseDto> addPulse(@Valid @RequestBody PulseDto dto) {
        return new ResponseEntity<>(pulseService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/marketplace/pulses/{id}")
    public ResponseEntity<PulseDto> updatePulse(@PathVariable("id") Long id, @Valid @RequestBody PulseDto dto) {
        return ResponseEntity.ok(pulseService.update(id, dto));
    }

    @DeleteMapping("/marketplace/pulses/{id}")
    public ResponseEntity<String> deletePulse(@PathVariable("id") Long id) {
        pulseService.delete(id);
        return ResponseEntity.ok("Pulse deleted successfully");
    }

    // --- MARKETPLACE: HERBS ---
    @GetMapping("/marketplace/herbs")
    public ResponseEntity<PageResponseDto<HerbDto>> getAllHerbs(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(herbService.getAll(pageNo, pageSize, sortBy, sortDir));
    }

    @PostMapping("/marketplace/herbs")
    public ResponseEntity<HerbDto> addHerb(@Valid @RequestBody HerbDto dto) {
        return new ResponseEntity<>(herbService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/marketplace/herbs/{id}")
    public ResponseEntity<HerbDto> updateHerb(@PathVariable("id") Long id, @Valid @RequestBody HerbDto dto) {
        return ResponseEntity.ok(herbService.update(id, dto));
    }

    @DeleteMapping("/marketplace/herbs/{id}")
    public ResponseEntity<String> deleteHerb(@PathVariable("id") Long id) {
        herbService.delete(id);
        return ResponseEntity.ok("Herb deleted successfully");
    }

    // --- FORUM ---
    @GetMapping("/forum/posts")
    public ResponseEntity<PageResponseDto<ForumPostDto>> getAllPosts(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(forumService.getAllPosts(pageNo, pageSize, sortBy, sortDir));
    }

    // --- SUPPORT ---
    @GetMapping("/support-requests")
    public ResponseEntity<PageResponseDto<SupportRequestDto>> getAllSupportRequests(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(supportRequestService.getAllRequests(pageNo, pageSize, sortBy, sortDir));
    }
}
