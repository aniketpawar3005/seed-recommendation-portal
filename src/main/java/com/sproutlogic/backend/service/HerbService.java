package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.HerbDto;
import com.sproutlogic.backend.dto.PageResponseDto;

public interface HerbService {
    HerbDto create(HerbDto dto);
    HerbDto getById(Long id);
    PageResponseDto<HerbDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir);
    HerbDto update(Long id, HerbDto dto);
    void delete(Long id);
}
