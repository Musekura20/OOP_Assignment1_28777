package com.auca.taxclearance;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.revenueofficer.RevenueOfficer;

import java.time.LocalDate;

public class TaxClearance implements Identifiable, Validatable {

    // Six required fields
    private String clearanceId;
    private RegisteredTaxpayer taxpayer;
    private LocalDate requestDate;
    private LocalDate expiryDate;
    private String status;
    private RevenueOfficer approvedBy;

    public TaxClearance(
            String clearanceId,
            RegisteredTaxpayer taxpayer,
            LocalDate requestDate,
            LocalDate expiryDate,
            String status,
            RevenueOfficer approvedBy) {

        this.clearanceId = clearanceId;
        this.taxpayer = taxpayer;
        this.requestDate = requestDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.approvedBy = approvedBy;
    }

    public String getClearanceId() {
        return clearanceId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public RevenueOfficer getApprovedBy() {
        return approvedBy;
    }

    @Override
    public String getId() {
        return clearanceId;
    }

    @Override
    public String getDisplayName() {
        return "Tax Clearance " + clearanceId;
    }

    @Override
    public boolean isActive() {
        return "APPROVED".equalsIgnoreCase(status)
                && expiryDate != null
                && !expiryDate.isBefore(LocalDate.now());
    }

    @Override
    public void validate() throws ValidationException {

        if (clearanceId == null || clearanceId.trim().isEmpty()) {
            throw new ValidationException("Clearance ID is required.");
        }

        if (taxpayer == null) {
            throw new ValidationException("A taxpayer must be selected.");
        }

        if (!taxpayer.isActive()) {
            throw new ValidationException(
                    "Only active taxpayers can receive tax clearance.");
        }

        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Request date cannot be in the future.");
        }

        if (expiryDate == null || !expiryDate.isAfter(requestDate)) {
            throw new ValidationException(
                    "Expiry date must be after the request date.");
        }

        if (status == null ||
                !(status.equals("PENDING") ||
                        status.equals("APPROVED") ||
                        status.equals("REJECTED") ||
                        status.equals("EXPIRED"))) {
            throw new ValidationException("Invalid clearance status.");
        }

        if ("APPROVED".equalsIgnoreCase(status)) {

            if (approvedBy == null) {
                throw new ValidationException(
                        "An approving revenue officer is required.");
            }

            if (!approvedBy.isActive()) {
                throw new ValidationException(
                        "The approving revenue officer must be active.");
            }
        }
    }

    @Override
    public void printDetails() {

        System.out.println("Clearance ID: " + clearanceId);
        System.out.println("Taxpayer: " + taxpayer.getDisplayName());
        System.out.println("TIN: " + taxpayer.getTin());
        System.out.println("Request Date: " + requestDate);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Status: " + status);

        if (approvedBy != null) {
            System.out.println("Approved By: " + approvedBy.getDisplayName());
            System.out.println("Staff Number: " + approvedBy.getStaffNumber());
        }
    }

    @Override
    public String getSummary() {

        return "Clearance " + clearanceId
                + " | Taxpayer: " + taxpayer.getDisplayName()
                + " | Status: " + status;
    }
}

