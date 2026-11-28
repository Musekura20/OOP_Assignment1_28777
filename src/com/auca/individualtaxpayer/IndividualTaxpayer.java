package com.auca.individualtaxpayer;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IndividualTaxpayer extends RegisteredTaxpayer {

    // Six fields required by the assignment
    private String nationalId;
    private String occupation;
    private String businessName;
    private LocalDate businessStartDate;
    private BigDecimal annualTurnover;
    private boolean resident;

    public IndividualTaxpayer(
            String partyId,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            LocalDate dateOfBirth,
            String tin,
            LocalDate registrationDate,
            String taxpayerStatus,
            String district,
            String sector,
            String taxOffice,
            String nationalId,
            String occupation,
            String businessName,
            LocalDate businessStartDate,
            BigDecimal annualTurnover,
            boolean resident) {

        super(partyId, firstName, lastName, email, phoneNumber,
                dateOfBirth, tin, registrationDate, taxpayerStatus,
                district, sector, taxOffice);

        this.nationalId = nationalId;
        this.occupation = occupation;
        this.businessName = businessName;
        this.businessStartDate = businessStartDate;
        this.annualTurnover = annualTurnover;
        this.resident = resident;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getBusinessName() {
        return businessName;
    }

    public LocalDate getBusinessStartDate() {
        return businessStartDate;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public boolean isResident() {
        return resident;
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();

        if (nationalId == null || !nationalId.matches("[0-9]{16}")) {
            throw new ValidationException(
                    "National ID must contain exactly 16 digits.");
        }

        if (occupation == null || occupation.trim().length() < 2) {
            throw new ValidationException(
                    "Occupation must contain at least 2 characters.");
        }

        if (businessStartDate == null ||
                businessStartDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Business start date cannot be in the future.");
        }

        if (getDateOfBirth() != null &&
                businessStartDate.isBefore(getDateOfBirth())) {
            throw new ValidationException(
                    "Business start date cannot be before date of birth.");
        }

        if (annualTurnover == null ||
                annualTurnover.compareTo(BigDecimal.ZERO) < 0 ||
                annualTurnover.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                annualTurnover.stripTrailingZeros().scale() > 2) {
            throw new ValidationException(
                    "Annual turnover must be between 0 and 999999999999.99, with at most 2 decimal places.");
        }
    }

    @Override
    public String getSummary() {
        return "Individual Taxpayer: " + getDisplayName()
                + " | TIN: " + getTin()
                + " | National ID: " + nationalId;
    }

    @Override
    public void printDetails() {
        super.printDetails();

        System.out.println("National ID: " + nationalId);
        System.out.println("Occupation: " + occupation);
        System.out.println("Business Name: " + businessName);
        System.out.println("Business Start Date: " + businessStartDate);
        System.out.println("Annual Turnover: " + annualTurnover);
        System.out.println("Resident: " + resident);
    }
}

