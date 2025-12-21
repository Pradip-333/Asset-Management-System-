package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.SoftwareProvision;

import java.util.List;

public interface SoftwareProvisionService {
    List<SoftwareProvision> bulkProvision(List<String> softwareNames, List<String> employeeIds);

    List<SoftwareProvision> getByEmployee(String employeeId);
}

