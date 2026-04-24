package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.PulseDto;
import com.sproutlogic.backend.dto.PageResponseDto;

public interface PulseService {
    PulseDto create(PulseDto dto);
    PulseDto getById(Long id);
    PageResponseDto<PulseDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir);
    PulseDto update(Long id, PulseDto dto);
    void delete(Long id);
}
