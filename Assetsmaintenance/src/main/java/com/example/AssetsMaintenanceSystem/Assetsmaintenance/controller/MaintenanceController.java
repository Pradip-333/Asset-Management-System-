package com.example.AssetsMaintenanceSystem.Assetsmaintenance.controller;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto.MaintenanceLogDto;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.MaintenanceLog;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.MaintenanceService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService service;
    private final ModelMapper mapper;

    @Autowired
    public MaintenanceController(MaintenanceService service, ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public MaintenanceLogDto create(@Valid @RequestBody MaintenanceLogDto dto) {
        MaintenanceLog entity = mapper.map(dto, MaintenanceLog.class);
        MaintenanceLog saved = service.create(entity);
        return mapper.map(saved, MaintenanceLogDto.class);
    }

@GetMapping
public List<MaintenanceLogDto> getAllSimple() {
    Page<MaintenanceLog> p = service.getAll(PageRequest.of(0, 100));
    return p.stream()
            .map(e -> mapper.map(e, MaintenanceLogDto.class))
            .toList();
}


    @GetMapping("/{id}")
    public MaintenanceLogDto getById(@PathVariable Long id) {
        return mapper.map(service.getById(id), MaintenanceLogDto.class);
    }

    @PutMapping("/{id}")
    public MaintenanceLogDto update(@PathVariable Long id, @Valid @RequestBody MaintenanceLogDto dto) {
        MaintenanceLog updated = mapper.map(dto, MaintenanceLog.class);
        return mapper.map(service.update(id, updated), MaintenanceLogDto.class);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/search")
    public List<MaintenanceLogDto> searchByAsset(@RequestParam String assetId) {
        return service.findByAssetId(assetId)
                .stream()
                .map(e -> mapper.map(e, MaintenanceLogDto.class))
                .collect(Collectors.toList());
    }
}

