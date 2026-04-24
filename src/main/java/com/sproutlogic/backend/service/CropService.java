package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.CropDto;

import com.sproutlogic.backend.dto.PageResponseDto;

public interface CropService {
    CropDto createCrop(CropDto cropDto);
    CropDto getCropById(Long cropId);
    PageResponseDto<CropDto> getAllCrops(int pageNo, int pageSize, String sortBy, String sortDir);
    CropDto updateCrop(Long cropId, CropDto cropDto);
    void deleteCrop(Long cropId);
}
