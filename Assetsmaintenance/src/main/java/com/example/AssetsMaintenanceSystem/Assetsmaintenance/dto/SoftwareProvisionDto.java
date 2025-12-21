package com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto;


import lombok.Data;
import java.time.LocalDate;

@Data
public class SoftwareProvisionDto {
    private Long provisionId;
    private String employeeId;
    private String softwareName;
    private Boolean isFree;
    private LocalDate assignedDate;
}

