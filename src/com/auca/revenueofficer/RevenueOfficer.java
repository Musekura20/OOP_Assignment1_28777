package com.auca.revenueofficer;

import com.auca.abstracts.TaxParty;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RevenueOfficer extends TaxParty {

    // Six fields required by the assignment
    private String staffNumber;
    private String department;
    private String role;
    private LocalDate hireDate;
    private BigDecimal approvalLimit;
    private boolean active;

    public RevenueOfficer(
            String partyId,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            LocalDate dateOfBirth,
            String staffNumber,
            String department,
            String role,
            LocalDate hireDate,
            BigDecimal approvalLimit,
            boolean active) {

        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);

        this.staffNumber = staffNumber;
        this.department = department;
        this.role = role;
        this.hireDate = hireDate;
        this.approvalLimit = approvalLimit;
        this.active = active;
    }

    public String getStaffNumber() {
        return staffNumber;
    }

    public String getDepartment() {
        return department;
    }

    public String getRole() {
        return role;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public BigDecimal getApprovalLimit() {
        return approvalLimit;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();

        if (staffNumber == null || staffNumber.trim().isEmpty()) {
            throw new ValidationException("Staff number is required.");
        }

        if (department == null || department.trim().length() < 2) {
            throw new ValidationException("Department must contain at least 2 characters.");
        }

        if (role == null || role.trim().length() < 2) {
            throw new ValidationException("Role must contain at least 2 characters.");
        }

        if (hireDate == null || hireDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Hire date cannot be in the future.");
        }

        if (hireDate.isBefore(getDateOfBirth())) {
            throw new ValidationException("Hire date cannot be before date of birth.");
        }

        if (approvalLimit == null ||
                approvalLimit.compareTo(BigDecimal.ZERO) < 0 ||
                approvalLimit.compareTo(new BigDecimal("999999999999.99")) > 0 ||
                approvalLimit.stripTrailingZeros().scale() > 2) {
            throw new ValidationException(
                    "Approval limit must be between 0 and 999999999999.99, with at most 2 decimal places.");
        }
    }

    @Override
    public String getSummary() {
        return "Revenue Officer: " + getDisplayName()
                + " | Staff Number: " + staffNumber
                + " | Department: " + department;
    }

    @Override
    public void printDetails() {
        super.printDetails();

        System.out.println("Staff Number: " + staffNumber);
        System.out.println("Department: " + department);
        System.out.println("Role: " + role);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Approval Limit: " + approvalLimit);
        System.out.println("Active: " + active);
    }
}
