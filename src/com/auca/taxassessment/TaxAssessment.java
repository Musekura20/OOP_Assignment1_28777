package com.auca.taxassessment;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.taxdeclaration.TaxDeclaration;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxAssessment implements Identifiable, Validatable {

    // Six required fields
    private String assessmentId;
    private TaxDeclaration declaration;
    private BigDecimal assessedTax;
    private BigDecimal adjustmentAmount;
    private LocalDate assessmentDate;
    private String status;

    public TaxAssessment(
            String assessmentId,
            TaxDeclaration declaration,
            BigDecimal assessedTax,
            BigDecimal adjustmentAmount,
            LocalDate assessmentDate,
            String status) {

        this.assessmentId = assessmentId;
        this.declaration = declaration;
        this.assessedTax = assessedTax;
        this.adjustmentAmount = adjustmentAmount;
        this.assessmentDate = assessmentDate;
        this.status = status;
    }

    public String getAssessmentId() {
        return assessmentId;
    }

    public TaxDeclaration getDeclaration() {
        return declaration;
    }

    public BigDecimal getAssessedTax() {
        return assessedTax;
    }

    public BigDecimal getAdjustmentAmount() {
        return adjustmentAmount;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String getId() {
        return assessmentId;
    }

    @Override
    public String getDisplayName() {
        return "Assessment " + assessmentId;
    }

    @Override
    public boolean isActive() {
        return "DRAFT".equalsIgnoreCase(status)
                || "CONFIRMED".equalsIgnoreCase(status);
    }

    // Calculate the final assessment amount
    public BigDecimal calculateAssessmentTotal() {

        return assessedTax.add(adjustmentAmount);
    }

    @Override
    public void validate() throws ValidationException {

        if (assessmentId == null || assessmentId.trim().isEmpty()) {
            throw new ValidationException("Assessment ID is required.");
        }

        if (declaration == null) {
            throw new ValidationException("A declaration must be selected.");
        }

        if ("REJECTED".equalsIgnoreCase(declaration.getStatus())) {
            throw new ValidationException(
                    "A rejected declaration cannot be assessed.");
        }

        if (assessedTax == null ||
                assessedTax.compareTo(BigDecimal.ZERO) < 0 ||
                assessedTax.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                assessedTax.stripTrailingZeros().scale() > 2) {
            throw new ValidationException(
                    "Assessed tax must be between 0 and 999999999999.99, with at most 2 decimal places.");
        }

        if (adjustmentAmount == null ||
                adjustmentAmount.compareTo(new BigDecimal("-999999999999.99")) < 0 ||
                adjustmentAmount.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                adjustmentAmount.stripTrailingZeros().scale() > 2) {
            throw new ValidationException(
                    "Adjustment amount is invalid.");
        }

        if (assessmentDate == null ||
                assessmentDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Assessment date cannot be in the future.");
        }

        if (status == null ||
                !(status.equals("DRAFT") ||
                        status.equals("CONFIRMED") ||
                        status.equals("CANCELLED"))) {
            throw new ValidationException("Invalid assessment status.");
        }

        if (calculateAssessmentTotal().compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException(
                    "Assessment total cannot be negative.");
        }
    }

    @Override
    public void printDetails() {

        System.out.println("Assessment ID: " + assessmentId);
        System.out.println("Declaration: " + declaration.getDeclarationId());
        System.out.println("Assessed Tax: " + assessedTax);
        System.out.println("Adjustment Amount: " + adjustmentAmount);
        System.out.println("Assessment Total: " + calculateAssessmentTotal());
        System.out.println("Assessment Date: " + assessmentDate);
        System.out.println("Status: " + status);
    }

    @Override
    public String getSummary() {

        return "Assessment " + assessmentId
                + " | Total: " + calculateAssessmentTotal()
                + " | Status: " + status;
    }
}

