package com.auca.corporatetaxpayer;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CorporateTaxpayer extends RegisteredTaxpayer {

    // Six fields required by the assignment
    private String companyRegistrationNo;
    private String legalName;
    private LocalDate incorporationDate;
    private String businessSector;
    private String authorizedRepresentative;
    private BigDecimal annualTurnover;

    public CorporateTaxpayer(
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
            String companyRegistrationNo,
            String legalName,
            LocalDate incorporationDate,
            String businessSector,
            String authorizedRepresentative,
            BigDecimal annualTurnover) {

        super(partyId, firstName, lastName, email, phoneNumber,
                dateOfBirth, tin, registrationDate, taxpayerStatus,
                district, sector, taxOffice);

        this.companyRegistrationNo = companyRegistrationNo;
        this.legalName = legalName;
        this.incorporationDate = incorporationDate;
        this.businessSector = businessSector;
        this.authorizedRepresentative = authorizedRepresentative;
        this.annualTurnover = annualTurnover;
    }

    public String getCompanyRegistrationNo() {
        return companyRegistrationNo;
    }

    public String getLegalName() {
        return legalName;
    }

    public LocalDate getIncorporationDate() {
        return incorporationDate;
    }

    public String getBusinessSector() {
        return businessSector;
    }

    public String getAuthorizedRepresentative() {
        return authorizedRepresentative;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    @Override
    public String getDisplayName() {
        return legalName;
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();

        if (companyRegistrationNo == null ||
                !companyRegistrationNo.matches("[A-Z0-9-]{5,30}")) {
            throw new ValidationException(
                    "Company registration number must contain 5-30 uppercase letters, digits or hyphens.");
        }

        if (legalName == null || legalName.trim().length() < 2) {
            throw new ValidationException(
                    "Legal name must contain at least 2 characters.");
        }

        if (incorporationDate == null ||
                incorporationDate.isAfter(LocalDate.now())) {
            throw new ValidationException(
                    "Incorporation date cannot be in the future.");
        }

        if (incorporationDate.isAfter(getRegistrationDate())) {
            throw new ValidationException(
                    "Incorporation date cannot be after taxpayer registration date.");
        }

        if (businessSector == null || businessSector.trim().length() < 2) {
            throw new ValidationException(
                    "Business sector must contain at least 2 characters.");
        }

        if (authorizedRepresentative == null ||
                authorizedRepresentative.trim().length() < 2) {
            throw new ValidationException(
                    "Authorized representative must contain at least 2 characters.");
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
        return "Corporate Taxpayer: " + legalName
                + " | TIN: " + getTin()
                + " | Registration No: " + companyRegistrationNo;
    }

    @Override
    public void printDetails() {
        super.printDetails();

        System.out.println("Company Registration No: " + companyRegistrationNo);
        System.out.println("Legal Name: " + legalName);
        System.out.println("Incorporation Date: " + incorporationDate);
        System.out.println("Business Sector: " + businessSector);
        System.out.println("Authorized Representative: " + authorizedRepresentative);
        System.out.println("Annual Turnover: " + annualTurnover);
    }
}

