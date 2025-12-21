package com.example.AssetsMaintenanceSystem.Assetsmaintenance.controller;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto.SoftwareProvisionDto;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity.SoftwareProvision;
import com.example.AssetsMaintenanceSystem.Assetsmaintenance.services.SoftwareProvisionService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/software/provision")
public class SoftwareProvisionController {

    private final SoftwareProvisionService service;
    private final ModelMapper mapper;

    @Autowired
    public SoftwareProvisionController(SoftwareProvisionService service, ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }


    @PostMapping("/bulk")
    public List<SoftwareProvisionDto> bulkProvision(@RequestBody ProvisionRequest request) {
        List<SoftwareProvision> created = service.bulkProvision(request.getSoftwareNames(), request.getEmployeeIds());
        return created.stream().map(p -> mapper.map(p, SoftwareProvisionDto.class)).collect(Collectors.toList());
    }

    @GetMapping("/{employeeId}")
    public List<SoftwareProvisionDto> getByEmployee(@PathVariable String employeeId) {
        return service.getByEmployee(employeeId).stream()
                .map(p -> mapper.map(p, SoftwareProvisionDto.class))
                .collect(Collectors.toList());
    }


    public static class ProvisionRequest {
        private List<String> softwareNames;
        private List<String> employeeIds;

        public List<String> getSoftwareNames() { return softwareNames; }
        public void setSoftwareNames(List<String> softwareNames) { this.softwareNames = softwareNames; }
        public List<String> getEmployeeIds() { return employeeIds; }
        public void setEmployeeIds(List<String> employeeIds) { this.employeeIds = employeeIds; }
    }
}

