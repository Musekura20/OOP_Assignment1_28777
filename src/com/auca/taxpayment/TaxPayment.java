package com.auca.taxpayment;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;
import com.auca.taxassessment.TaxAssessment;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxPayment implements Identifiable, Validatable {

    // Six required fields
    private String paymentId;
    private TaxAssessment assessment;
    private String paymentReference;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentMethod;

    public TaxPayment(
            String paymentId,
            TaxAssessment assessment,
            String paymentReference,
            BigDecimal amount,
            LocalDate paymentDate,
            String paymentMethod) {

        this.paymentId = paymentId;
        this.assessment = assessment;
        this.paymentReference = paymentReference;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public String getId() {
        return paymentId;
    }

    @Override
    public String getDisplayName() {
        return "Payment " + paymentId;
    }

    @Override
    public boolean isActive() {
        return assessment != null
                && "CONFIRMED".equalsIgnoreCase(assessment.getStatus());
    }

    @Override
    public void validate() throws ValidationException {

        if (paymentId == null || paymentId.trim().isEmpty()) {
            throw new ValidationException("Payment ID is required.");
        }

        if (assessment == null) {
            throw new ValidationException("An assessment must be selected.");
        }

        if (!"CONFIRMED".equalsIgnoreCase(assessment.getStatus())) {
            throw new ValidationException(
                    "Payment can only be made against a confirmed assessment.");
        }

        if (paymentReference == null ||
                paymentReference.trim().isEmpty()) {
            throw new ValidationException("Payment reference is required.");
        }

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0 ||
                amount.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                amount.stripTrailingZeros().scale() > 2) {
            throw new ValidationException(
                    "Payment amount must be positive, not exceed 999999999999.99, and have at most 2 decimal places.");
        }

        if (paymentDate == null ||
                paymentDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Payment date cannot be in the future.");
        }

        if (paymentMethod == null ||
                !(paymentMethod.equals("CASH") ||
                        paymentMethod.equals("BANK_TRANSFER") ||
                        paymentMethod.equals("MOBILE_MONEY") ||
                        paymentMethod.equals("CARD"))) {
            throw new ValidationException(
                    "Invalid payment method.");
        }
    }

    @Override
    public void printDetails() {

        System.out.println("Payment ID: " + paymentId);
        System.out.println("Assessment ID: " + assessment.getAssessmentId());
        System.out.println("Payment Reference: " + paymentReference);
        System.out.println("Amount: " + amount);
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Payment Method: " + paymentMethod);
    }

    @Override
    public String getSummary() {

        return "Payment " + paymentId
                + " | Amount: " + amount
                + " | Reference: " + paymentReference;
    }
}

