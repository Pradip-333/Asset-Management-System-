package com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity;

import com.example.AssetsMaintenanceSystem.Assetsmaintenance.utils.Constant;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "maintenance_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @Size(max = 50, message = "Asset ID cannot exceed 50 characters")
    @Column(nullable = true, length = 50)
    private String assetId;

    @NotBlank(message = "Employee ID is required")
    private String employeeId;

    @PastOrPresent(message = "Maintenance date cannot be in the future")
    private LocalDate maintenanceDate;

    @NotBlank(message = "Maintenance type is required")
    private String maintenanceType;

    @Column(columnDefinition = Constant.TEXT)
    private String notes; // optional
}
