package com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "software_provision")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SoftwareProvision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long provisionId;

    @NotBlank(message = "Employee ID cannot be empty")
    @Column(nullable = false)
    private String employeeId;

    @NotBlank(message = "Software name cannot be empty")
    @Column(nullable = false)
    private String softwareName;

    private Boolean isFree; // optional

    @PastOrPresent(message = "Assigned date cannot be a future date")
    private LocalDate assignedDate;
}
