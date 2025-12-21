package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.impl;


import com.example.AssetsMaintenanceSystem.Assetsmaintenance.utils.Constant;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.SoftwareAccessRequest;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.exception.ResourceNotFoundException;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.repository.SoftwareAccessRequestRepository;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.SoftwareAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class SoftwareAccessServiceImpl implements SoftwareAccessService {

    private final SoftwareAccessRequestRepository repo;

    @Autowired
    public SoftwareAccessServiceImpl(SoftwareAccessRequestRepository repo) {
        this.repo = repo;
    }

    @Override
    public SoftwareAccessRequest create(SoftwareAccessRequest req) {
        req.setStatus(Constant.Requested);
        req.setRequestDate(LocalDate.now());
        return repo.save(req);
    }

    @Override
    public SoftwareAccessRequest getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SoftwareAccessRequest", "id", id));
    }

    @Override
    public SoftwareAccessRequest updateStatus(Long id, String newStatus) {
        SoftwareAccessRequest existing = getById(id);
        existing.setStatus(newStatus);
        return repo.save(existing);
    }
}

