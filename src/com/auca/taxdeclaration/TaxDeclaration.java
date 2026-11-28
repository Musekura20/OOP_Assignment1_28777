package com.auca.taxdeclaration;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.taxobligation.TaxObligation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class TaxDeclaration implements Identifiable, Validatable {

    // Six required fields
    private String declarationId;
    private TaxObligation obligation;
    private LocalDate filingDate;
    private BigDecimal taxableAmount;
    private BigDecimal declaredTax;
    private String status;

    public TaxDeclaration(
            String declarationId,
            TaxObligation obligation,
            LocalDate filingDate,
            BigDecimal taxableAmount,
            BigDecimal declaredTax,
            String status) {

        this.declarationId = declarationId;
        this.obligation = obligation;
        this.filingDate = filingDate;
        this.taxableAmount = taxableAmount;
        this.declaredTax = declaredTax;
        this.status = status;
    }

    public String getDeclarationId() {
        return declarationId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public LocalDate getFilingDate() {
        return filingDate;
    }

    public BigDecimal getTaxableAmount() {
        return taxableAmount;
    }

    public BigDecimal getDeclaredTax() {
        return declaredTax;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String getId() {
        return declarationId;
    }

    @Override
    public String getDisplayName() {
        return "Declaration " + declarationId;
    }

    @Override
    public boolean isActive() {
        return "SUBMITTED".equalsIgnoreCase(status)
                || "LATE".equalsIgnoreCase(status);
    }

    // Calculate the expected tax using the tax rate
    public BigDecimal calculateExpectedTax() {

        return taxableAmount
                .multiply(obligation.getTaxType().getRate())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    @Override
    public void validate() throws ValidationException {

        if (declarationId == null || declarationId.trim().isEmpty()) {
            throw new ValidationException("Declaration ID is required.");
        }

        if (obligation == null) {
            throw new ValidationException("A tax obligation must be selected.");
        }

        if (filingDate == null || filingDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Filing date cannot be in the future.");
        }

        if (taxableAmount == null ||
                taxableAmount.compareTo(BigDecimal.ZERO) < 0 ||
                taxableAmount.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                taxableAmount.stripTrailingZeros().scale() > 2) {
            throw new ValidationException(
                    "Taxable amount must be between 0 and 999999999999.99, with at most 2 decimal places.");
        }

        if (declaredTax == null ||
                declaredTax.compareTo(BigDecimal.ZERO) < 0 ||
                declaredTax.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                declaredTax.stripTrailingZeros().scale() > 2) {
            throw new ValidationException(
                    "Declared tax must be between 0 and 999999999999.99, with at most 2 decimal places.");
        }

        if (status == null ||
                !(status.equals("DRAFT") ||
                        status.equals("SUBMITTED") ||
                        status.equals("LATE") ||
                        status.equals("REJECTED") ||
                        status.equals("APPROVED"))) {
            throw new ValidationException("Invalid declaration status.");
        }

        if (filingDate.isBefore(obligation.getPeriodStart())) {
            throw new ValidationException(
                    "Filing date cannot be before the obligation period.");
        }

        BigDecimal expectedTax = calculateExpectedTax();

        BigDecimal difference = declaredTax.subtract(expectedTax).abs();

        if (difference.compareTo(new BigDecimal("0.01")) > 0) {
            throw new ValidationException(
                    "Declared tax does not match the expected tax. Expected: "
                            + expectedTax);
        }
    }

    @Override
    public void printDetails() {

        System.out.println("Declaration ID: " + declarationId);
        System.out.println("Obligation: " + obligation.getObligationId());
        System.out.println("Filing Date: " + filingDate);
        System.out.println("Taxable Amount: " + taxableAmount);
        System.out.println("Declared Tax: " + declaredTax);
        System.out.println("Expected Tax: " + calculateExpectedTax());
        System.out.println("Status: " + status);
    }

    @Override
    public String getSummary() {

        return "Declaration " + declarationId
                + " | Declared Tax: " + declaredTax
                + " | Status: " + status;
    }
}

