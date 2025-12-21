package com.example.AssetsMaintenanceSystem.Assetsmaintenance.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class SoftwareAccessRequestDto {
    private Long requestId;

    @NotBlank
    private String employeeId;

    @NotBlank
    private String softwareName;
    private String status;
    private LocalDate requestDate;
}

