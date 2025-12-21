package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.impl;


import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.AssetBrandMapping;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.utils.Constant;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.repository.AssetBrandMappingRepository;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.AssetBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AssetBrandServiceImpl implements AssetBrandService {

    private final AssetBrandMappingRepository repo;

    @Autowired
    public AssetBrandServiceImpl(AssetBrandMappingRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<AssetBrandMapping> markEligibleByBrand(String brand) {
        List<AssetBrandMapping> assets = repo.findByBrand(brand);
        LocalDate now = LocalDate.now();
        for (AssetBrandMapping a : assets) {
            a.setReplacementStatus(Constant.Eligible);
            a.setUpdatedDate(now);
            repo.save(a);
        }
        return assets;
    }

    @Override
    public List<AssetBrandMapping> getEligibleByBrand(String brand) {
        return repo.findByBrandAndReplacementStatus(brand, Constant.Eligible);
    }

    @Override
    public void markReplaced(List<String> assetIds) {
        List<AssetBrandMapping> assets = repo.findByAssetIdIn(assetIds);
        LocalDate now = LocalDate.now();
        for (AssetBrandMapping a : assets) {
            a.setReplacementStatus(Constant.REPLACED);
            a.setUpdatedDate(now);
            repo.save(a);
        }
    }
}
