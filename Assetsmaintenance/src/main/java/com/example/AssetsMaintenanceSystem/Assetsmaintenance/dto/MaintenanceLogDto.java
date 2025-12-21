package com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MaintenanceLogDto {
    private Long logId;

    @NotBlank
    @Size(max = 50)
    private String assetId;

    private String employeeId;

    private LocalDate maintenanceDate;

    @NotBlank(message = "Maintenance type is required")
    private String maintenanceType;

    private String notes;
}

