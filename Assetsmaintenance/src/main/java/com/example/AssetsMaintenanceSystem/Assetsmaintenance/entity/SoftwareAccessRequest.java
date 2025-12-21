package com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "software_access_request")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SoftwareAccessRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;

    @NotBlank(message = "Employee ID cannot be blank")
    @Column(nullable = false)
    private String employeeId;

    @NotBlank(message = "Software name cannot be blank")
    @Column(nullable = false)
    private String softwareName;



    @NotBlank(message = "Status cannot be blank")
    private String status;

    @PastOrPresent(message = "Request date cannot be in the future")
    private LocalDate requestDate;
}
