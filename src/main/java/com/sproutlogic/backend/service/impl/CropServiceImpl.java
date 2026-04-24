package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.CropDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.Crop;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.CropRepository;
import com.sproutlogic.backend.service.CropService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class CropServiceImpl implements CropService {

    private CropRepository cropRepository;

    @Override
    public CropDto createCrop(CropDto cropDto) {
        Crop crop = mapToEntity(cropDto);
        Crop saved = cropRepository.save(crop);
        return mapToDto(saved);
    }

    private Crop mapToEntity(CropDto dto) {
        Crop entity = new Crop();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setWeatherConditions(dto.getWeatherConditions());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setWaterRequirements(dto.getWaterRequirements());
        entity.setFertilizerRecommendations(dto.getFertilizerRecommendations());
        entity.setYieldExpectations(dto.getYieldExpectations());
        entity.setDiseasesAndPrevention(dto.getDiseasesAndPrevention());
        entity.setDescription(dto.getDescription());
        entity.setImageUrl(dto.getImageUrl());
        return entity;
    }

    @Override
    public CropDto getCropById(Long cropId) {
        Crop crop = cropRepository.findById(cropId)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found with id: " + cropId));
        return mapToDto(crop);
    }

    @Override
    public PageResponseDto<CropDto> getAllCrops(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Crop> items = cropRepository.findAll(pageable);
        List<CropDto> content = items.getContent().stream().map(this::mapToDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public CropDto updateCrop(Long cropId, CropDto cropDto) {
        Crop crop = cropRepository.findById(cropId)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found with id: " + cropId));
        crop.setName(cropDto.getName());
        crop.setSoilType(cropDto.getSoilType());
        crop.setWeatherConditions(cropDto.getWeatherConditions());
        crop.setSeason(cropDto.getSeason());
        crop.setDuration(cropDto.getDuration());
        crop.setWaterRequirements(cropDto.getWaterRequirements());
        crop.setFertilizerRecommendations(cropDto.getFertilizerRecommendations());
        crop.setYieldExpectations(cropDto.getYieldExpectations());
        crop.setDiseasesAndPrevention(cropDto.getDiseasesAndPrevention());
        crop.setDescription(cropDto.getDescription());
        crop.setImageUrl(cropDto.getImageUrl());
        Crop updated = cropRepository.save(crop);
        return mapToDto(updated);
    }

    @Override
    public void deleteCrop(Long cropId) {
        Crop crop = cropRepository.findById(cropId)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found with id: " + cropId));
        cropRepository.delete(crop);
    }

    private CropDto mapToDto(Crop crop) {
        CropDto dto = new CropDto();
        dto.setId(crop.getId());
        dto.setName(crop.getName());
        dto.setSoilType(crop.getSoilType());
        dto.setWeatherConditions(crop.getWeatherConditions());
        dto.setSeason(crop.getSeason());
        dto.setDuration(crop.getDuration());
        dto.setWaterRequirements(crop.getWaterRequirements());
        dto.setFertilizerRecommendations(crop.getFertilizerRecommendations());
        dto.setYieldExpectations(crop.getYieldExpectations());
        dto.setDiseasesAndPrevention(crop.getDiseasesAndPrevention());
        dto.setDescription(crop.getDescription());
        dto.setImageUrl(crop.getImageUrl());
        return dto;
    }
}
