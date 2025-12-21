package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.impl;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.utils.Constant;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.MaintenanceLog;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.exception.ResourceNotFoundException;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.repository.MaintenanceLogRepository;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.MaintenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

    private final MaintenanceLogRepository repo;

    @Autowired
    public MaintenanceServiceImpl(MaintenanceLogRepository repo) {
        this.repo = repo;
    }

    @Override
    public MaintenanceLog create(MaintenanceLog log) {
        return repo.save(log);
    }

    @Override
    public Page<MaintenanceLog> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public MaintenanceLog getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Constant.MaintenanceLog, "id", id));
    }

    @Override
    public MaintenanceLog update(Long id, MaintenanceLog updated) {
        MaintenanceLog existing = getById(id);
        existing.setAssetId(updated.getAssetId());
        existing.setMaintenanceDate(updated.getMaintenanceDate());
        existing.setMaintenanceType(updated.getMaintenanceType());
        existing.setNotes(updated.getNotes());
        existing.setEmployeeId(updated.getEmployeeId());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        MaintenanceLog existing = getById(id);
        repo.delete(existing);
    }

    @Override
    public List<MaintenanceLog> findByAssetId(String assetId) {
        return repo.findByAssetId(assetId);
    }
}

