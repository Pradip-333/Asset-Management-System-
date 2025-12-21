package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services;


import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.SoftwareAccessRequest;

public interface SoftwareAccessService {
    SoftwareAccessRequest create(SoftwareAccessRequest req);
    SoftwareAccessRequest getById(Long id);
    SoftwareAccessRequest updateStatus(Long id, String newStatus);
}

