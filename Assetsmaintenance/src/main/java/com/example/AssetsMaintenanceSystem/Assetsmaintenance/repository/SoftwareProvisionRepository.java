package com.example.AssetsMaintenanceSystem.Assetsmaintenance.repository;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.SoftwareProvision;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SoftwareProvisionRepository extends JpaRepository<SoftwareProvision, Long> {
    List<SoftwareProvision> findByEmployeeId(String employeeId);
}

