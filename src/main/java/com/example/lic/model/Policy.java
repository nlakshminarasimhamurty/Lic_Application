package com.example.lic.model;

import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Policy {

    @NotBlank
    private String policyHolderName;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfBirth;

    @NotBlank
    private String aadharCardNumber;

    @NotBlank
    private String panCardNumber;

    @NotBlank
    private String phoneNumber;

    @DecimalMin(value = "0.0", inclusive = true)
    private Double height;

    @DecimalMin(value = "0.0", inclusive = true)
    private Double weight;

    @DecimalMin(value = "0.0", inclusive = true)
    private Double pptAmount;

    @NotBlank
    private String policyNumber;

    @NotBlank
    private String policyName;

    @NotNull
    @Min(1)
    private Integer instalmentDuration; // in months

    @NotNull
    @DecimalMin("0.0")
    private Double instalmentAmount;

    @NotNull
    @DecimalMin("0.0")
    private Double sumAssured;

    // NEW optional fields
    @Email
    private String policyHolderEmail;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate nextInstallmentDate;

    // Getters and setters for all fields (including new ones)
    public String getPolicyHolderName() { return policyHolderName; }
    public void setPolicyHolderName(String policyHolderName) { this.policyHolderName = policyHolderName; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getAadharCardNumber() { return aadharCardNumber; }
    public void setAadharCardNumber(String aadharCardNumber) { this.aadharCardNumber = aadharCardNumber; }

    public String getPanCardNumber() { return panCardNumber; }
    public void setPanCardNumber(String panCardNumber) { this.panCardNumber = panCardNumber; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public Double getHeight() { return height; }
    public void setHeight(Double height) { this.height = height; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public Double getPptAmount() { return pptAmount; }
    public void setPptAmount(Double pptAmount) { this.pptAmount = pptAmount; }

    public String getPolicyNumber() { return policyNumber; }
    public void setPolicyNumber(String policyNumber) { this.policyNumber = policyNumber; }

    public String getPolicyName() { return policyName; }
    public void setPolicyName(String policyName) { this.policyName = policyName; }

    public Integer getInstalmentDuration() { return instalmentDuration; }
    public void setInstalmentDuration(Integer instalmentDuration) { this.instalmentDuration = instalmentDuration; }

    public Double getInstalmentAmount() { return instalmentAmount; }
    public void setInstalmentAmount(Double instalmentAmount) { this.instalmentAmount = instalmentAmount; }

    public Double getSumAssured() { return sumAssured; }
    public void setSumAssured(Double sumAssured) { this.sumAssured = sumAssured; }

    public String getPolicyHolderEmail() { return policyHolderEmail; }
    public void setPolicyHolderEmail(String policyHolderEmail) { this.policyHolderEmail = policyHolderEmail; }

    public LocalDate getNextInstallmentDate() {
        return this.nextInstallmentDate;
    }
    public void setNextInstallmentDate(LocalDate date) {
        this.nextInstallmentDate = date;
    }
}
