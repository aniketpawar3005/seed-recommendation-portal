package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.PulseDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.Pulse;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.PulseRepository;
import com.sproutlogic.backend.service.PulseService;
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
public class PulseServiceImpl implements PulseService {

    private PulseRepository repository;

    @Override
    public PulseDto create(PulseDto dto) {
        Pulse entity = mapToEntity(dto);
        Pulse saved = repository.save(entity);
        return mapToDto(saved);
    }

    @Override
    public PulseDto getById(Long id) {
        Pulse entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pulse not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    public PageResponseDto<PulseDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Pulse> items = repository.findAll(pageable);
        List<PulseDto> content = items.getContent().stream().map(this::mapToDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public PulseDto update(Long id, PulseDto dto) {
        Pulse entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pulse not found with id: " + id));

        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());

        Pulse updated = repository.save(entity);
        return mapToDto(updated);
    }

    @Override
    public void delete(Long id) {
        Pulse entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pulse not found with id: " + id));
        repository.delete(entity);
    }

    private Pulse mapToEntity(PulseDto dto) {
        Pulse entity = new Pulse();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());
        return entity;
    }

    private PulseDto mapToDto(Pulse entity) {
        PulseDto dto = new PulseDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setSoilType(entity.getSoilType());
        dto.setSeason(entity.getSeason());
        dto.setDuration(entity.getDuration());
        dto.setDescription(entity.getDescription());
        dto.setFarmingTips(entity.getFarmingTips());
        return dto;
    }
}

