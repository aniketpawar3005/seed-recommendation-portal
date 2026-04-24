package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.SeedDto;
import com.sproutlogic.backend.dto.PageResponseDto;

public interface SeedService {
    SeedDto create(SeedDto dto);

    SeedDto getById(Long id);

    PageResponseDto<SeedDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir);

    SeedDto update(Long id, SeedDto dto);

    void delete(Long id);
}
