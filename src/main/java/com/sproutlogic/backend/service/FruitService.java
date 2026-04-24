package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.FruitDto;
import com.sproutlogic.backend.dto.PageResponseDto;

public interface FruitService {
    FruitDto create(FruitDto dto);
    FruitDto getById(Long id);
    PageResponseDto<FruitDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir);
    FruitDto update(Long id, FruitDto dto);
    void delete(Long id);
}
