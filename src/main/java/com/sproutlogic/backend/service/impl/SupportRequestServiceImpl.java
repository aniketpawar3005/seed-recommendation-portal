package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.SupportRequestDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.SupportRequest;
import com.sproutlogic.backend.entity.User;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.SupportRequestRepository;
import com.sproutlogic.backend.repository.UserRepository;
import com.sproutlogic.backend.service.SupportRequestService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class SupportRequestServiceImpl implements SupportRequestService {

    private final SupportRequestRepository repository;
    private final UserRepository userRepository;

    @Override
    public SupportRequestDto createRequest(SupportRequestDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dto.getUserId()));

        SupportRequest request = new SupportRequest();
        request.setSubject(dto.getSubject());
        request.setIssue(dto.getIssue());
        request.setStatus("PENDING");
        request.setCreatedAt(LocalDateTime.now());
        request.setUser(user);

        SupportRequest saved = repository.save(request);
        return mapToDto(saved);
    }

    @Override
    public SupportRequestDto getRequestById(Long id) {
        SupportRequest request = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Request not found with id: " + id));
        return mapToDto(request);
    }

    @Override
    public List<SupportRequestDto> getUserRequests(Long userId) {
        return repository.findByUserId(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PageResponseDto<SupportRequestDto> getAllRequests(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<SupportRequest> items = repository.findAll(pageable);
        List<SupportRequestDto> content = items.getContent().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public SupportRequestDto updateStatus(Long id, String status) {
        SupportRequest request = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Request not found with id: " + id));
        request.setStatus(status);
        SupportRequest updated = repository.save(request);
        return mapToDto(updated);
    }

    private SupportRequestDto mapToDto(SupportRequest entity) {
        SupportRequestDto dto = new SupportRequestDto();
        dto.setId(entity.getId());
        dto.setSubject(entity.getSubject());
        dto.setIssue(entity.getIssue());
        dto.setStatus(entity.getStatus());
        dto.setCreatedAt(entity.getCreatedAt());
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getId());
        }
        return dto;
    }
}

