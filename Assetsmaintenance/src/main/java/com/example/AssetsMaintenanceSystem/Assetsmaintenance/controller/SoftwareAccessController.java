package com.example.AssetsMaintenanceSystem.Assetsmaintenance.controller;


import com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto.SoftwareAccessRequestDto;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.SoftwareAccessRequest;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.SoftwareAccessService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/software/access-request")
public class SoftwareAccessController {

    private final SoftwareAccessService service;
    private final ModelMapper mapper;

    @Autowired
    public SoftwareAccessController(SoftwareAccessService service, ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public SoftwareAccessRequestDto create(@Valid @RequestBody SoftwareAccessRequestDto dto) {
        SoftwareAccessRequest ent = mapper.map(dto, SoftwareAccessRequest.class);
        SoftwareAccessRequest saved = service.create(ent);
        return mapper.map(saved, SoftwareAccessRequestDto.class);
    }

    @GetMapping("/{id}")
    public SoftwareAccessRequestDto getById(@PathVariable Long id) {
        return mapper.map(service.getById(id), SoftwareAccessRequestDto.class);
    }

    @PutMapping("/{id}")
    public SoftwareAccessRequestDto updateStatus(@PathVariable Long id, @RequestParam String status) {
        SoftwareAccessRequest updated = service.updateStatus(id, status);
        return mapper.map(updated, SoftwareAccessRequestDto.class);
    }
}

