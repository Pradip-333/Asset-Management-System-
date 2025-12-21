package com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto;


import lombok.Data;
import java.time.LocalDate;

@Data
public class AssetBrandDto {
    private Long id;
    private String assetId;
    private String employeeId;
    private String brand;
    private String replacementStatus;
    private LocalDate updatedDate;
}

