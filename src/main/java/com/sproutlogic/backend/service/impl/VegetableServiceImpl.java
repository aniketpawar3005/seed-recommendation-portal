package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.VegetableDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.Vegetable;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.VegetableRepository;
import com.sproutlogic.backend.service.VegetableService;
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
public class VegetableServiceImpl implements VegetableService {

    private VegetableRepository repository;

    @Override
    public VegetableDto create(VegetableDto dto) {
        Vegetable entity = mapToEntity(dto);
        Vegetable saved = repository.save(entity);
        return mapToDto(saved);
    }

    @Override
    public VegetableDto getById(Long id) {
        Vegetable entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vegetable not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    public PageResponseDto<VegetableDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Vegetable> items = repository.findAll(pageable);
        List<VegetableDto> content = items.getContent().stream().map(this::mapToDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public VegetableDto update(Long id, VegetableDto dto) {
        Vegetable entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vegetable not found with id: " + id));

        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());

        Vegetable updated = repository.save(entity);
        return mapToDto(updated);
    }

    @Override
    public void delete(Long id) {
        Vegetable entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vegetable not found with id: " + id));
        repository.delete(entity);
    }

    private Vegetable mapToEntity(VegetableDto dto) {
        Vegetable entity = new Vegetable();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());
        return entity;
    }

    private VegetableDto mapToDto(Vegetable entity) {
        VegetableDto dto = new VegetableDto();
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

