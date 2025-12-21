package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.MaintenanceLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface MaintenanceService {
    MaintenanceLog create(MaintenanceLog log);
    Page<MaintenanceLog> getAll(Pageable pageable);
    MaintenanceLog getById(Long id);
    MaintenanceLog update(Long id, MaintenanceLog updated);
    void delete(Long id);
    List<MaintenanceLog> findByAssetId(String assetId);
}
