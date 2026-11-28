package com.auca.abstracts;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Validatable;
import com.auca.exceptions.ValidationException;

import java.time.LocalDate;

public abstract class TaxParty implements Identifiable, Validatable {

    // Six required private fields
    private String partyId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;

    // Constructor
    public TaxParty(String partyId, String firstName, String lastName,
                    String email, String phoneNumber, LocalDate dateOfBirth) {

        this.partyId = partyId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
    }

    // Getters
    public String getPartyId() {
        return partyId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    // Required by Identifiable
    @Override
    public String getId() {
        return partyId;
    }

    @Override
    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    // Each child class defines its own active status
    @Override
    public abstract boolean isActive();

    // Common validation
    @Override
    public void validate() throws ValidationException {

        if (partyId == null || partyId.trim().isEmpty()) {
            throw new ValidationException("Party ID is required.");
        }

        if (firstName == null || firstName.trim().length() < 2) {
            throw new ValidationException("First name must have at least 2 characters.");
        }

        if (lastName == null || lastName.trim().length() < 2) {
            throw new ValidationException("Last name must have at least 2 characters.");
        }

        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                || email.length() > 120) {
            throw new ValidationException("Enter a valid email address.");
        }

        if (phoneNumber == null || !phoneNumber.matches("\\+?[0-9]{10,15}")) {
            throw new ValidationException("Phone number must contain 10-15 digits.");
        }

        if (dateOfBirth == null || !dateOfBirth.isBefore(LocalDate.now())) {
            throw new ValidationException("Date of birth must be in the past.");
        }
    }

    @Override
    public void printDetails() {
        System.out.println("Party ID: " + partyId);
        System.out.println("Name: " + getDisplayName());
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Date of Birth: " + dateOfBirth);
    }

    @Override
    public String getSummary() {
        return getDisplayName() + " (ID: " + partyId + ")";
    }
}

