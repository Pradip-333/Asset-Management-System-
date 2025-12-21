package com.example.AssetsMaintenanceSystem.Assetsmaintenance.repository;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.AssetBrandMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetBrandMappingRepository extends JpaRepository<AssetBrandMapping, Long> {
    List<AssetBrandMapping> findByBrandAndReplacementStatus(String brand, String replacementStatus);
    List<AssetBrandMapping> findByBrand(String brand);
    List<AssetBrandMapping> findByAssetIdIn(List<String> assetIds);
}

