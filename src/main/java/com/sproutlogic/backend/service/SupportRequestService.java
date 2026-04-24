package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.SupportRequestDto;

import java.util.List;
import com.sproutlogic.backend.dto.PageResponseDto;

public interface SupportRequestService {
    SupportRequestDto createRequest(SupportRequestDto dto);
    SupportRequestDto getRequestById(Long id);
    List<SupportRequestDto> getUserRequests(Long userId);
    PageResponseDto<SupportRequestDto> getAllRequests(int pageNo, int pageSize, String sortBy, String sortDir); // For Admin
    SupportRequestDto updateStatus(Long id, String status); // For Admin
}
