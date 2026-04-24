package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.VegetableDto;
import com.sproutlogic.backend.service.VegetableService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sproutlogic.backend.dto.PageResponseDto;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/vegetables")
@AllArgsConstructor
public class VegetableController {

    private VegetableService service;

    @PostMapping
    public ResponseEntity<VegetableDto> create(@Valid @RequestBody VegetableDto dto) {
        return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VegetableDto> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<VegetableDto>> getAll(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(service.getAll(pageNo, pageSize, sortBy, sortDir));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VegetableDto> update(@PathVariable("id") Long id, @Valid @RequestBody VegetableDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.ok("Item deleted successfully");
    }
}
