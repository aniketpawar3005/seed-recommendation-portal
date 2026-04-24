package com.sproutlogic.backend.controller;

import com.sproutlogic.backend.dto.PageResponseDto;
import com.sproutlogic.backend.dto.SupportRequestDto;
import com.sproutlogic.backend.service.SupportRequestService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/support")
@AllArgsConstructor
public class SupportRequestController {

    private SupportRequestService service;

    @PostMapping
    public ResponseEntity<SupportRequestDto> create(@Valid @RequestBody SupportRequestDto dto) {
        return new ResponseEntity<>(service.createRequest(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupportRequestDto> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.getRequestById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SupportRequestDto>> getUserRequests(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(service.getUserRequests(userId));
    }

    @GetMapping
    public ResponseEntity<PageResponseDto<SupportRequestDto>> getAll(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir) {
        return ResponseEntity.ok(service.getAllRequests(pageNo, pageSize, sortBy, sortDir));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<SupportRequestDto> updateStatus(@PathVariable("id") Long id, @RequestParam("status") String status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }
}
