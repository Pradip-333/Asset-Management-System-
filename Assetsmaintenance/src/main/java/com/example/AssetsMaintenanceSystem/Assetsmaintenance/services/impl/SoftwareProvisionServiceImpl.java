package com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.impl;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.SoftwareProvision;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.repository.SoftwareProvisionRepository;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.SoftwareProvisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SoftwareProvisionServiceImpl implements SoftwareProvisionService {

    private final SoftwareProvisionRepository repo;

    @Autowired
    public SoftwareProvisionServiceImpl(SoftwareProvisionRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<SoftwareProvision> bulkProvision(List<String> softwareNames, List<String> employeeIds) {
        List<SoftwareProvision> created = new ArrayList<>();
        LocalDate now = LocalDate.now();
        for (String emp : employeeIds) {
            for (String soft : softwareNames) {
                SoftwareProvision p = SoftwareProvision.builder()
                        .employeeId(emp)
                        .softwareName(soft)
                        .isFree(Boolean.TRUE)
                        .assignedDate(now)
                        .build();
                created.add(repo.save(p));
            }
        }
        return created;
    }

    @Override
    public List<SoftwareProvision> getByEmployee(String employeeId) {
        return repo.findByEmployeeId(employeeId);
    }
}

