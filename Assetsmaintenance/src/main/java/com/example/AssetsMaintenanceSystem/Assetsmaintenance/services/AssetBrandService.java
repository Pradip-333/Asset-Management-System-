package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services;


import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.AssetBrandMapping;

import java.util.List;

public interface AssetBrandService {
    List<AssetBrandMapping> markEligibleByBrand(String brand);
    List<AssetBrandMapping> getEligibleByBrand(String brand);
    void markReplaced(List<String> assetIds);
}

