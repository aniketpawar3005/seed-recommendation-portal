package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.HerbDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.Herb;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.HerbRepository;
import com.sproutlogic.backend.service.HerbService;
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
public class HerbServiceImpl implements HerbService {

    private HerbRepository repository;

    @Override
    public HerbDto create(HerbDto dto) {
        Herb entity = mapToEntity(dto);
        Herb saved = repository.save(entity);
        return mapToDto(saved);
    }

    @Override
    public HerbDto getById(Long id) {
        Herb entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Herb not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    public PageResponseDto<HerbDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Herb> items = repository.findAll(pageable);
        List<HerbDto> content = items.getContent().stream().map(this::mapToDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public HerbDto update(Long id, HerbDto dto) {
        Herb entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Herb not found with id: " + id));

        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());

        Herb updated = repository.save(entity);
        return mapToDto(updated);
    }

    @Override
    public void delete(Long id) {
        Herb entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Herb not found with id: " + id));
        repository.delete(entity);
    }

    private Herb mapToEntity(HerbDto dto) {
        Herb entity = new Herb();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());
        return entity;
    }

    private HerbDto mapToDto(Herb entity) {
        HerbDto dto = new HerbDto();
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

