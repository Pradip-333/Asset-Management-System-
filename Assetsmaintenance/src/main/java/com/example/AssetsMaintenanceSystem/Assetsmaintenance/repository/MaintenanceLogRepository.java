package com.example.AssetsMaintenanceSystem.Assetsmaintenance.repository;


import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.MaintenanceLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceLogRepository extends JpaRepository<MaintenanceLog, Long> {
    List<MaintenanceLog> findByAssetId(String assetId);
}

