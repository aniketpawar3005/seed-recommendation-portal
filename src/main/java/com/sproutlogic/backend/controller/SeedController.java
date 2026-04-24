package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.SeedDto;
import com.sproutlogic.backend.service.SeedService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sproutlogic.backend.dto.PageResponseDto;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/seeds")
@AllArgsConstructor
public class SeedController {

    private SeedService service;

    @PostMapping
    public ResponseEntity<SeedDto> create(@Valid @RequestBody SeedDto dto) {
        return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeedDto> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<SeedDto>> getAll(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(service.getAll(pageNo, pageSize, sortBy, sortDir));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SeedDto> update(@PathVariable("id") Long id, @Valid @RequestBody SeedDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.ok("Item deleted successfully");
    }
}
