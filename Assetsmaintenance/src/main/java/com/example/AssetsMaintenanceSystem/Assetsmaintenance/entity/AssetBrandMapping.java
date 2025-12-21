package com.example.AssetsMaintenanceSystem.Assetsmaintenance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "asset_brand_mapping")
public class AssetBrandMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Asset ID cannot be empty")
    @Size(max = 50, message = "Asset ID cannot exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String assetId;

    private String employeeId;

    @NotBlank(message = "Brand cannot be empty")
    private String brand;

    @NotBlank(message = "Replacement status is required")
    private String replacementStatus;

    @PastOrPresent(message = "Updated date cannot be in the future")
    private LocalDate updatedDate;

    public AssetBrandMapping() {}

    public AssetBrandMapping(Long id, String assetId, String employeeId, String brand,
                             String replacementStatus, LocalDate updatedDate) {
        this.id = id;
        this.assetId = assetId;
        this.employeeId = employeeId;
        this.brand = brand;
        this.replacementStatus = replacementStatus;
        this.updatedDate = updatedDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getReplacementStatus() {
        return replacementStatus;
    }

    public void setReplacementStatus(String replacementStatus) {
        this.replacementStatus = replacementStatus;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        this.updatedDate = updatedDate;
    }
}
