package com.sproutlogic.backend.service.impl;

import com.sproutlogic.backend.dto.FruitDto;
import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.entity.Fruit;
import com.sproutlogic.backend.exception.ResourceNotFoundException;
import com.sproutlogic.backend.repository.FruitRepository;
import com.sproutlogic.backend.service.FruitService;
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
public class FruitServiceImpl implements FruitService {

    private FruitRepository repository;

    @Override
    public FruitDto create(FruitDto dto) {
        Fruit entity = mapToEntity(dto);
        Fruit saved = repository.save(entity);
        return mapToDto(saved);
    }

    @Override
    public FruitDto getById(Long id) {
        Fruit entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fruit not found with id: " + id));
        return mapToDto(entity);
    }

    @Override
    public PageResponseDto<FruitDto> getAll(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Fruit> items = repository.findAll(pageable);
        List<FruitDto> content = items.getContent().stream().map(this::mapToDto).collect(Collectors.toList());

        return new PageResponseDto<>(content, items.getNumber(), items.getSize(),
                items.getTotalElements(), items.getTotalPages(), items.isLast());
    }

    @Override
    public FruitDto update(Long id, FruitDto dto) {
        Fruit entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fruit not found with id: " + id));

        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());

        Fruit updated = repository.save(entity);
        return mapToDto(updated);
    }

    @Override
    public void delete(Long id) {
        Fruit entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fruit not found with id: " + id));
        repository.delete(entity);
    }

    private Fruit mapToEntity(FruitDto dto) {
        Fruit entity = new Fruit();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setSoilType(dto.getSoilType());
        entity.setSeason(dto.getSeason());
        entity.setDuration(dto.getDuration());
        entity.setDescription(dto.getDescription());
        entity.setFarmingTips(dto.getFarmingTips());
        return entity;
    }

    private FruitDto mapToDto(Fruit entity) {
        FruitDto dto = new FruitDto();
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

