package com.auca.abstracts;

import com.auca.exceptions.ValidationException;

import java.time.LocalDate;

public abstract class RegisteredTaxpayer extends TaxParty {

    // Six required private fields
    private String tin;
    private LocalDate registrationDate;
    private String taxpayerStatus;
    private String district;
    private String sector;
    private String taxOffice;

    // Constructor
    public RegisteredTaxpayer(String partyId, String firstName, String lastName,
                              String email, String phoneNumber, LocalDate dateOfBirth,
                              String tin, LocalDate registrationDate,
                              String taxpayerStatus, String district,
                              String sector, String taxOffice) {

        // Call the parent constructor
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);

        this.tin = tin;
        this.registrationDate = registrationDate;
        this.taxpayerStatus = taxpayerStatus;
        this.district = district;
        this.sector = sector;
        this.taxOffice = taxOffice;
    }

    // Getters
    public String getTin() {
        return tin;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public String getTaxpayerStatus() {
        return taxpayerStatus;
    }

    public String getDistrict() {
        return district;
    }

    public String getSector() {
        return sector;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    // A taxpayer is active when the status is ACTIVE
    @Override
    public boolean isActive() {
        return taxpayerStatus != null
                && taxpayerStatus.equalsIgnoreCase("ACTIVE");
    }

    // Validate taxpayer information
    @Override
    public void validate() throws ValidationException {

        // Validate inherited information first
        super.validate();

        if (tin == null || !tin.matches("[0-9]{9}")) {
            throw new ValidationException("TIN must contain exactly 9 digits.");
        }

        if (registrationDate == null
                || !registrationDate.isBefore(LocalDate.now().plusDays(1))) {
            throw new ValidationException("Registration date cannot be in the future.");
        }

        if (registrationDate.isBefore(getDateOfBirth())) {
            throw new ValidationException("Registration date cannot be before date of birth.");
        }

        if (taxpayerStatus == null
                || !(taxpayerStatus.equalsIgnoreCase("ACTIVE")
                || taxpayerStatus.equalsIgnoreCase("INACTIVE")
                || taxpayerStatus.equalsIgnoreCase("SUSPENDED"))) {
            throw new ValidationException("Invalid taxpayer status.");
        }

        if (district == null || district.trim().isEmpty()) {
            throw new ValidationException("District is required.");
        }

        if (sector == null || sector.trim().isEmpty()) {
            throw new ValidationException("Sector is required.");
        }

        if (taxOffice == null || taxOffice.trim().isEmpty()) {
            throw new ValidationException("Tax office is required.");
        }
    }

    @Override
    public void printDetails() {

        // Display common party information
        super.printDetails();

        System.out.println("TIN: " + tin);
        System.out.println("Registration Date: " + registrationDate);
        System.out.println("Taxpayer Status: " + taxpayerStatus);
        System.out.println("District: " + district);
        System.out.println("Sector: " + sector);
        System.out.println("Tax Office: " + taxOffice);
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | TIN: " + tin;
    }
}

