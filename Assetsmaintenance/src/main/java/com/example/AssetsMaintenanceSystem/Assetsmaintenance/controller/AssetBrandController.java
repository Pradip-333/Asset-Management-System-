package com.example.AssetsMaintenanceSystem.Assetsmaintenance.controller;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto.AssetBrandDto;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.AssetBrandService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/asset/brand")
public class AssetBrandController {

    private final AssetBrandService service;
    private final ModelMapper mapper;

    @Autowired
    public AssetBrandController(AssetBrandService service, ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping("/{brand}/eligible")
    public List<AssetBrandDto> getEligible(@PathVariable String brand) {
        return service.getEligibleByBrand(brand).stream()
                .map(a -> mapper.map(a, AssetBrandDto.class))
                .collect(Collectors.toList());
    }

    @PostMapping("/{brand}/mark-eligible")
    public List<AssetBrandDto> markEligible(@PathVariable String brand) {
        return service.markEligibleByBrand(brand).stream()
                .map(a -> mapper.map(a, AssetBrandDto.class))
                .collect(Collectors.toList());
    }


    @PostMapping("/replace")
    public void replaceAssets(@RequestBody List<String> assetIds) {
        service.markReplaced(assetIds);
    }
}

