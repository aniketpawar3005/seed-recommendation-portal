package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.CropDto;
import com.sproutlogic.backend.service.CropService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sproutlogic.backend.dto.PageResponseDto;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/crops")
@AllArgsConstructor
public class CropController {

    private CropService cropService;

    @PostMapping
    public ResponseEntity<CropDto> createCrop(@Valid @RequestBody CropDto cropDto) {
        return new ResponseEntity<>(cropService.createCrop(cropDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CropDto> getCrop(@PathVariable("id") Long id) {
        return ResponseEntity.ok(cropService.getCropById(id));
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<CropDto>> getAllCrops(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(cropService.getAllCrops(pageNo, pageSize, sortBy, sortDir));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CropDto> updateCrop(@PathVariable("id") Long id, @Valid @RequestBody CropDto cropDto) {
        return ResponseEntity.ok(cropService.updateCrop(id, cropDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCrop(@PathVariable("id") Long id) {
        cropService.deleteCrop(id);
        return ResponseEntity.ok("Crop deleted successfully");
    }
}
