package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.VegetableDto;
import com.sproutlogic.backend.dto.PageResponseDto;

public interface VegetableService {
    VegetableDto create(VegetableDto dto);
    VegetableDto getById(Long id);
    PageResponseDto<VegetableDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir);
    VegetableDto update(Long id, VegetableDto dto);
    void delete(Long id);
}
