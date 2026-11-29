package com.auca.main;

import com.auca.individualtaxpayer.IndividualTaxpayer;
import com.auca.corporatetaxpayer.CorporateTaxpayer;
import com.auca.revenueofficer.RevenueOfficer;
import com.auca.taxtype.TaxType;
import com.auca.taxobligation.TaxObligation;
import com.auca.taxdeclaration.TaxDeclaration;
import com.auca.taxassessment.TaxAssessment;
import com.auca.taxpayment.TaxPayment;
import com.auca.penalty.Penalty;
import com.auca.taxrefund.TaxRefund;
import com.auca.taxclearance.TaxClearance;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static final Scanner INPUT = new Scanner(System.in);

    // Fixed-size arrays
    private static final IndividualTaxpayer[] individuals =
            new IndividualTaxpayer[100];

    private static final CorporateTaxpayer[] companies =
            new CorporateTaxpayer[100];

    private static final RevenueOfficer[] officers =
            new RevenueOfficer[50];

    private static final TaxType[] taxTypes =
            new TaxType[50];

    private static final TaxObligation[] obligations =
            new TaxObligation[300];

    private static final TaxDeclaration[] declarations =
            new TaxDeclaration[300];

    private static final TaxAssessment[] assessments =
            new TaxAssessment[300];

    private static final TaxPayment[] payments =
            new TaxPayment[300];

    private static final Penalty[] penalties =
            new Penalty[300];

    private static final TaxRefund[] refunds =
            new TaxRefund[100];

    private static final TaxClearance[] clearances =
            new TaxClearance[100];

    // Record counters
    private static int individualCount = 0;
    private static int companyCount = 0;
    private static int officerCount = 0;
    private static int taxTypeCount = 0;
    private static int obligationCount = 0;
    private static int declarationCount = 0;
    private static int assessmentCount = 0;
    private static int paymentCount = 0;
    private static int penaltyCount = 0;
    private static int refundCount = 0;
    private static int clearanceCount = 0;

    private static boolean running = true;

    public static void main(String[] args) {

        System.out.println("Welcome to TAMS!");

        while (running) {

            displayMenu();

            System.out.print("Select option: ");
            String choice = INPUT.nextLine().trim();

            try {
                int option = Integer.parseInt(choice);
                handleOption(option);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number.");
            }

            System.out.println();
        }

        INPUT.close();
    }

    // DISPLAY MENU
    private static void displayMenu() {

        System.out.println("==============================================");
        System.out.println("       TAX ADMINISTRATION MANAGEMENT");
        System.out.println("==============================================");

        System.out.println("1. Register Individual Taxpayer");
        System.out.println("2. Register Corporate Taxpayer");
        System.out.println("3. Register Revenue Officer");
        System.out.println("4. Register Tax Type");
        System.out.println("5. Create Tax Obligation");
        System.out.println("6. File Tax Declaration");
        System.out.println("7. Assess Declaration");
        System.out.println("8. Confirm Assessment");
        System.out.println("9. View All Records");
        System.out.println("10. View Declaration History");
        System.out.println("11. View Assessment History");
        System.out.println("12. Record Tax Payment");
        System.out.println("13. Calculate / Record Penalty");
        System.out.println("14. Request / Approve Refund");
        System.out.println("15. Request / Issue Tax Clearance");
        System.out.println("16. Search Record by ID / TIN");
        System.out.println("17. Update Eligible Record");
        System.out.println("18. View Taxpayer Statement");
        System.out.println("19. View Outstanding Balances");
        System.out.println("20. View Tax Reports");
        System.out.println("21. Demonstrate Polymorphism");

        System.out.println("----------------------------------------------");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }

    // HANDLE MENU SELECTION
    private static void handleOption(int option) {

        switch (option) {

            case 0:
                running = false;
                System.out.println("Thank you for using TAMS. Goodbye!");
                break;

            case 1:
                registerIndividual();
                break;

            case 2:
                registerCorporate();
                break;

            case 3:
                registerRevenueOfficer();
                break;

            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                System.out.println("Option " + option +
                        " will be implemented in the next stages.");
                break;

            default:
                System.out.println("Invalid option. Please choose 0-21.");
        }
    }

    // REGISTER INDIVIDUAL TAXPAYER
    private static void registerIndividual() {

        System.out.println("\n===== REGISTER INDIVIDUAL TAXPAYER =====");

        if (individualCount >= individuals.length) {
            System.out.println("Individual taxpayer storage is full.");
            return;
        }

        try {

            System.out.println("\n--- Personal Information ---");

            String partyId = readRequiredText("Party ID: ");
            String firstName = readName("First name: ");
            String lastName = readName("Last name: ");
            String email = readEmail();
            String phoneNumber = readPhoneNumber();

            LocalDate dateOfBirth =
                    readDate("Date of birth (YYYY-MM-DD): ",
                            null, LocalDate.now().minusDays(1));

            System.out.println("\n--- Tax Registration Information ---");

            String tin = readTin();

            LocalDate registrationDate =
                    readDate("Registration date (YYYY-MM-DD): ",
                            dateOfBirth, LocalDate.now());

            String taxpayerStatus = readTaxpayerStatus();
            String district = readRequiredText("District: ");
            String sector = readRequiredText("Sector: ");
            String taxOffice = readRequiredText("Tax office: ");

            System.out.println("\n--- Individual Information ---");

            String nationalId = readNationalId();
            String occupation = readName("Occupation: ");

            String businessName =
                    readRequiredText("Business name (enter NONE if not applicable): ");

            LocalDate businessStartDate =
                    readDate("Business start date (YYYY-MM-DD): ",
                            dateOfBirth, LocalDate.now());

            BigDecimal annualTurnover = readMoney("Annual turnover: ");
            boolean resident = readResidentStatus();

            IndividualTaxpayer taxpayer = new IndividualTaxpayer(
                    partyId, firstName, lastName, email, phoneNumber,
                    dateOfBirth, tin, registrationDate, taxpayerStatus,
                    district, sector, taxOffice, nationalId, occupation,
                    businessName, businessStartDate, annualTurnover, resident
            );

            taxpayer.validate();

            System.out.println("\n===== REVIEW TAXPAYER INFORMATION =====");
            taxpayer.printDetails();

            String confirmation =
                    readYesOrNo("\nSave this taxpayer? (YES/NO): ");

            if (confirmation.equals("YES")) {

                individuals[individualCount] = taxpayer;
                individualCount++;

                System.out.println("Individual taxpayer registered successfully!");

            } else {
                System.out.println("Registration cancelled. No record was saved.");
            }

        } catch (ValidationException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    // REGISTER CORPORATE TAXPAYER
    private static void registerCorporate() {

        System.out.println("\n===== REGISTER CORPORATE TAXPAYER =====");

        if (companyCount >= companies.length) {
            System.out.println("Corporate taxpayer storage is full.");
            return;
        }

        try {

            // PERSONAL / REPRESENTATIVE INFORMATION
            System.out.println("\n--- Representative Information ---");

            String partyId = readRequiredText("Party ID: ");
            String firstName = readName("First name: ");
            String lastName = readName("Last name: ");
            String email = readEmail();
            String phoneNumber = readPhoneNumber();

            LocalDate dateOfBirth =
                    readDate("Date of birth (YYYY-MM-DD): ",
                            null, LocalDate.now().minusDays(1));

            // TAX REGISTRATION INFORMATION
            System.out.println("\n--- Tax Registration Information ---");

            String tin = readTin();

            LocalDate registrationDate =
                    readDate("Registration date (YYYY-MM-DD): ",
                            dateOfBirth, LocalDate.now());

            String taxpayerStatus = readTaxpayerStatus();
            String district = readRequiredText("District: ");
            String sector = readRequiredText("Sector: ");
            String taxOffice = readRequiredText("Tax office: ");

            // COMPANY INFORMATION
            System.out.println("\n--- Company Information ---");

            String companyRegistrationNo = readCompanyRegistrationNo();

            String legalName = readName("Legal company name: ");

            LocalDate incorporationDate =
                    readDate("Incorporation date (YYYY-MM-DD): ",
                            null, LocalDate.now());

            String businessSector =
                    readRequiredText("Business sector: ");

            String authorizedRepresentative =
                    readName("Authorized representative: ");

            BigDecimal annualTurnover =
                    readMoney("Annual turnover: ");

            // CREATE CORPORATE TAXPAYER
            CorporateTaxpayer company = new CorporateTaxpayer(
                    partyId,
                    firstName,
                    lastName,
                    email,
                    phoneNumber,
                    dateOfBirth,
                    tin,
                    registrationDate,
                    taxpayerStatus,
                    district,
                    sector,
                    taxOffice,
                    companyRegistrationNo,
                    legalName,
                    incorporationDate,
                    businessSector,
                    authorizedRepresentative,
                    annualTurnover
            );

            // VALIDATE COMPLETE RECORD
            company.validate();

            // REVIEW INFORMATION
            System.out.println("\n===== REVIEW COMPANY INFORMATION =====");

            company.printDetails();

            String confirmation =
                    readYesOrNo("\nSave this company? (YES/NO): ");

            if (confirmation.equals("YES")) {

                companies[companyCount] = company;
                companyCount++;

                System.out.println("Corporate taxpayer registered successfully!");

            } else {

                System.out.println("Registration cancelled. No record was saved.");
            }

        } catch (ValidationException e) {

            System.out.println("Registration failed: " + e.getMessage());
        }
    }



    // REGISTER REVENUE OFFICER
    private static void registerRevenueOfficer() {

        System.out.println("\n===== REGISTER REVENUE OFFICER =====");

        if (officerCount >= officers.length) {
            System.out.println("Revenue officer storage is full.");
            return;
        }

        try {

            System.out.println("\n--- Personal Information ---");

            String partyId = readRequiredText("Party ID: ");
            String firstName = readName("First name: ");
            String lastName = readName("Last name: ");
            String email = readEmail();
            String phoneNumber = readPhoneNumber();

            LocalDate dateOfBirth =
                    readDate("Date of birth (YYYY-MM-DD): ",
                            null, LocalDate.now().minusDays(1));

            System.out.println("\n--- Employment Information ---");

            String staffNumber = readStaffNumber();
            String department = readName("Department: ");
            String role = readName("Role: ");

            LocalDate hireDate =
                    readDate("Hire date (YYYY-MM-DD): ",
                            dateOfBirth, LocalDate.now());

            BigDecimal approvalLimit =
                    readMoney("Approval limit: ");

            boolean active = readActiveStatus();

            RevenueOfficer officer = new RevenueOfficer(
                    partyId,
                    firstName,
                    lastName,
                    email,
                    phoneNumber,
                    dateOfBirth,
                    staffNumber,
                    department,
                    role,
                    hireDate,
                    approvalLimit,
                    active
            );

            officer.validate();

            System.out.println("\n===== REVIEW REVENUE OFFICER INFORMATION =====");
            officer.printDetails();

            String confirmation =
                    readYesOrNo("\nSave this revenue officer? (YES/NO): ");

            if (confirmation.equals("YES")) {

                officers[officerCount] = officer;
                officerCount++;

                System.out.println("Revenue officer registered successfully!");

            } else {
                System.out.println("Registration cancelled. No record was saved.");
            }

        } catch (ValidationException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    // READ STAFF NUMBER AND CHECK DUPLICATES
    private static String readStaffNumber() {

        while (true) {

            String staffNumber =
                    readRequiredText("Staff number: ").toUpperCase();

            if (staffNumber.length() < 3) {
                System.out.println("Staff number must contain at least 3 characters.");
                continue;
            }

            boolean duplicate = false;

            for (int i = 0; i < officerCount; i++) {

                if (officers[i].getStaffNumber().equalsIgnoreCase(staffNumber)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("This staff number is already registered.");
                continue;
            }

            return staffNumber;
        }
    }

    // READ OFFICER ACTIVE STATUS
    private static boolean readActiveStatus() {

        while (true) {

            System.out.print("Is the officer active? (YES/NO): ");
            String answer = INPUT.nextLine().trim();

            if (answer.equalsIgnoreCase("YES")) {
                return true;
            }

            if (answer.equalsIgnoreCase("NO")) {
                return false;
            }

            System.out.println("Please enter YES or NO.");
        }
    }
  // READ REQUIRED TEXT
    private static String readRequiredText(String message) {

        while (true) {

            System.out.print(message);
            String value = INPUT.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty. Please try again.");
        }
    }

    // READ NAME
    private static String readName(String message) {

        while (true) {

            String value = readRequiredText(message);

            if (value.length() >= 2) {
                return value;
            }

            System.out.println("Please enter at least 2 characters.");
        }
    }

    // READ EMAIL
    private static String readEmail() {

        while (true) {

            System.out.print("Email: ");
            String email = INPUT.nextLine().trim();

            String emailPattern =
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

            if (email.length() <= 120 &&
                    email.matches(emailPattern)) {

                return email;
            }

            System.out.println("Invalid email. Please enter a valid email address.");
        }
    }

    // READ PHONE NUMBER
    private static String readPhoneNumber() {

        while (true) {

            System.out.print("Phone number: ");
            String phone = INPUT.nextLine().trim();

            if (phone.matches("\\+?[0-9]{10,15}")) {
                return phone;
            }

            System.out.println(
                    "Invalid phone number. Enter 10-15 digits, optionally starting with +."
            );
        }
    }

    // READ DATE
    private static LocalDate readDate(
            String message,
            LocalDate earliestDate,
            LocalDate latestDate) {

        while (true) {

            System.out.print(message);
            String value = INPUT.nextLine().trim();

            try {

                LocalDate date = LocalDate.parse(value);

                if (earliestDate != null && date.isBefore(earliestDate)) {
                    System.out.println("Date cannot be before " + earliestDate + ".");
                    continue;
                }

                if (latestDate != null && date.isAfter(latestDate)) {
                    System.out.println("Date cannot be after " + latestDate + ".");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date. Use YYYY-MM-DD, for example 2000-05-12."
                );
            }
        }
    }

    // READ TIN
    private static String readTin() {

        while (true) {

            System.out.print("TIN (9 digits): ");
            String tin = INPUT.nextLine().trim();

            if (!tin.matches("[0-9]{9}")) {
                System.out.println("Invalid TIN. It must contain exactly 9 digits.");
                continue;
            }

            if (isTinAlreadyUsed(tin)) {
                System.out.println("This TIN is already registered. Enter another TIN.");
                continue;
            }

            return tin;
        }
    }

    // CHECK DUPLICATE TIN
    private static boolean isTinAlreadyUsed(String tin) {

        for (int i = 0; i < individualCount; i++) {

            if (individuals[i].getTin().equals(tin)) {
                return true;
            }
        }

        for (int i = 0; i < companyCount; i++) {

            if (companies[i].getTin().equals(tin)) {
                return true;
            }
        }

        return false;
    }

    // READ NATIONAL ID
    private static String readNationalId() {

        while (true) {

            System.out.print("National ID (16 digits): ");
            String nationalId = INPUT.nextLine().trim();

            if (!nationalId.matches("[0-9]{16}")) {
                System.out.println("Invalid National ID. It must contain exactly 16 digits.");
                continue;
            }

            boolean duplicate = false;

            for (int i = 0; i < individualCount; i++) {

                if (individuals[i].getNationalId().equals(nationalId)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("This National ID is already registered.");
                continue;
            }

            return nationalId;
        }
    }

    // READ COMPANY REGISTRATION NUMBER
    private static String readCompanyRegistrationNo() {

        while (true) {

            System.out.print("Company registration number: ");

            String registrationNo =
                    INPUT.nextLine().trim().toUpperCase();

            if (!registrationNo.matches("[A-Z0-9-]{5,30}")) {

                System.out.println(
                        "Invalid registration number. Use 5-30 uppercase letters, digits, or hyphens."
                );

                continue;
            }

            boolean duplicate = false;

            for (int i = 0; i < companyCount; i++) {

                if (companies[i].getCompanyRegistrationNo()
                        .equals(registrationNo)) {

                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println(
                        "This company registration number already exists. Enter another one."
                );
                continue;
            }

            return registrationNo;
        }
    }

    // READ TAXPAYER STATUS
    private static String readTaxpayerStatus() {

        while (true) {

            System.out.print("Taxpayer status (ACTIVE/INACTIVE/SUSPENDED): ");

            String status = INPUT.nextLine().trim().toUpperCase();

            if (status.equals("ACTIVE") ||
                    status.equals("INACTIVE") ||
                    status.equals("SUSPENDED")) {

                return status;
            }

            System.out.println(
                    "Invalid status. Choose ACTIVE, INACTIVE, or SUSPENDED."
            );
        }
    }

    // READ MONEY
    private static BigDecimal readMoney(String message) {

        while (true) {

            System.out.print(message);
            String value = INPUT.nextLine().trim();

            try {

                if (!value.matches("[0-9]+(\\.[0-9]{1,2})?")) {

                    System.out.println(
                            "Invalid amount. Use digits with a maximum of 2 decimal places."
                    );

                    continue;
                }

                BigDecimal amount = new BigDecimal(value);

                BigDecimal maximum =
                        new BigDecimal("999999999999.99");

                if (amount.compareTo(maximum) > 0) {
                    System.out.println("Amount exceeds the maximum allowed value.");
                    continue;
                }

                return amount;

            } catch (NumberFormatException e) {

                System.out.println("Invalid amount. Please try again.");
            }
        }
    }

    // READ RESIDENT STATUS
    private static boolean readResidentStatus() {

        while (true) {

            System.out.print("Is the taxpayer a resident? (YES/NO): ");

            String answer = INPUT.nextLine().trim();

            if (answer.equalsIgnoreCase("YES")) {
                return true;
            }

            if (answer.equalsIgnoreCase("NO")) {
                return false;
            }

            System.out.println("Please enter YES or NO.");
        }
    }

    // READ YES OR NO
    private static String readYesOrNo(String message) {

        while (true) {

            System.out.print(message);

            String answer = INPUT.nextLine().trim().toUpperCase();

            if (answer.equals("YES") || answer.equals("NO")) {
                return answer;
            }

            System.out.println("Please enter YES or NO.");
        }
    }
}

