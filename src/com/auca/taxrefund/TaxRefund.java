package com.auca.taxrefund;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.taxassessment.TaxAssessment;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxRefund implements Identifiable, Validatable {

    // Six required fields
    private String refundId;
    private RegisteredTaxpayer taxpayer;
    private TaxAssessment assessment;
    private BigDecimal requestedAmount;
    private LocalDate requestDate;
    private String status;

    public TaxRefund(
            String refundId,
            RegisteredTaxpayer taxpayer,
            TaxAssessment assessment,
            BigDecimal requestedAmount,
            LocalDate requestDate,
            String status) {

        this.refundId = refundId;
        this.taxpayer = taxpayer;
        this.assessment = assessment;
        this.requestedAmount = requestedAmount;
        this.requestDate = requestDate;
        this.status = status;
    }

    public String getRefundId() {
        return refundId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String getId() {
        return refundId;
    }

    @Override
    public String getDisplayName() {
        return "Refund " + refundId;
    }

    @Override
    public boolean isActive() {
        return "PENDING".equalsIgnoreCase(status);
    }

    @Override
    public void validate() throws ValidationException {

        if (refundId == null || refundId.trim().isEmpty()) {
            throw new ValidationException("Refund ID is required.");
        }

        if (taxpayer == null) {
            throw new ValidationException("A taxpayer must be selected.");
        }

        if (assessment == null) {
            throw new ValidationException("An assessment must be selected.");
        }

        if (!taxpayer.isActive()) {
            throw new ValidationException("The taxpayer must be active.");
        }

        if (assessment.getDeclaration() == null ||
                assessment.getDeclaration().getObligation() == null ||
                !assessment.getDeclaration().getObligation()
                        .getTaxpayer().getTin().equals(taxpayer.getTin())) {
            throw new ValidationException(
                    "The assessment must belong to the selected taxpayer.");
        }

        if (!"CONFIRMED".equalsIgnoreCase(assessment.getStatus())) {
            throw new ValidationException(
                    "A refund requires a confirmed assessment.");
        }

        if (requestedAmount == null ||
                requestedAmount.compareTo(BigDecimal.ZERO) <= 0 ||
                requestedAmount.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                requestedAmount.stripTrailingZeros().scale() > 2) {
            throw new ValidationException("Invalid requested refund amount.");
        }

        if (requestDate == null || requestDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Refund request date cannot be in the future.");
        }

        if (status == null ||
                !(status.equals("PENDING") ||
                        status.equals("APPROVED") ||
                        status.equals("REJECTED") ||
                        status.equals("PAID"))) {
            throw new ValidationException("Invalid refund status.");
        }
    }

    @Override
    public void printDetails() {

        System.out.println("Refund ID: " + refundId);
        System.out.println("Taxpayer: " + taxpayer.getDisplayName());
        System.out.println("TIN: " + taxpayer.getTin());
        System.out.println("Assessment ID: " + assessment.getAssessmentId());
        System.out.println("Requested Amount: " + requestedAmount);
        System.out.println("Request Date: " + requestDate);
        System.out.println("Status: " + status);
    }

    @Override
    public String getSummary() {

        return "Refund " + refundId
                + " | Amount: " + requestedAmount
                + " | Status: " + status;
    }
}

