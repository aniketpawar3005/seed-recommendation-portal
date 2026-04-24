package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.SeedDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.Seed;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.SeedRepository;
import com.sproutlogic.backend.service.SeedService;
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
public class SeedServiceImpl implements SeedService {

    private SeedRepository repository;

    @Override
    public SeedDto create(SeedDto dto) {
        Seed entity = mapToEntity(dto);
        Seed saved = repository.save(entity);
        return mapToDto(saved);
    }

    @Override
    public SeedDto getById(Long id) {
        Seed entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seed not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    public PageResponseDto<SeedDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Seed> items = repository.findAll(pageable);
        List<SeedDto> content = items.getContent().stream().map(this::mapToDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public SeedDto update(Long id, SeedDto dto) {
        Seed entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seed not found with id: " + id));

        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());

        Seed updated = repository.save(entity);
        return mapToDto(updated);
    }

    @Override
    public void delete(Long id) {
        Seed entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seed not found with id: " + id));
        repository.delete(entity);
    }

    private Seed mapToEntity(SeedDto dto) {
        Seed entity = new Seed();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());
        return entity;
    }

    private SeedDto mapToDto(Seed entity) {
        SeedDto dto = new SeedDto();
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

