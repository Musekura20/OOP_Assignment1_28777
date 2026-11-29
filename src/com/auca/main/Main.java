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
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.abstracts.TaxParty;
import com.auca.interfaces.Identifiable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
public class Main  {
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
    public static void main(String[] args)  {
        System.out.println("Welcome to TAMS!");
        while (running)  {
            displayMenu();
            System.out.print("Select option: ");
            String choice = INPUT.nextLine().trim();
            try  {
                int option = Integer.parseInt(choice);
                handleOption(option);
            }
            catch (NumberFormatException e)  {
                System.out.println("Please enter a valid menu number.");
            }
            System.out.println();
        }
        INPUT.close();
    }
    // DISPLAY MENU
    private static void displayMenu()  {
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
                registerTaxType();
                break;

            case 5:
                createObligation();
                break;

            case 6:
                fileDeclaration();
                break;

            case 7:
                assessDeclaration();
                break;

            case 8:
                confirmAssessment();
                break;

            case 9:
                viewAllRecords();
                break;

            case 10:
                viewDeclarationHistory();
                break;

            case 11:
                viewAssessmentHistory();
                break;

            case 12:
                recordPayment();
                break;

            case 13:
                recordPenalty();
                break;

            case 14:
                manageRefund();
                break;

            case 15:
                manageClearance();
                break;

            case 16:
                searchRecord();
                break;

            case 17:
                updateEligibleRecord();
                break;

            case 18:
                viewTaxpayerStatement();
                break;

            case 19:
                viewOutstandingBalances();
                break;

            case 20:
                viewTaxReports();
                break;

            case 21:
                demonstratePolymorphism();
                break;

            default:
                System.out.println("Invalid option. Please choose 0-21.");
        }
    }

    // REGISTER INDIVIDUAL TAXPAYER
    private static void registerIndividual()  {
        System.out.println("\n===== REGISTER INDIVIDUAL TAXPAYER =====");
        if (individualCount >= individuals.length)  {
            System.out.println("Individual taxpayer storage is full.");
            return;
        }
        try  {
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
            if (confirmation.equals("YES"))  {
                individuals[individualCount] = taxpayer;
                individualCount++;
                System.out.println("Individual taxpayer registered successfully!");
            }
            else  {
                System.out.println("Registration cancelled. No record was saved.");
            }
        }
        catch (ValidationException e)  {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }
    // REGISTER CORPORATE TAXPAYER
    private static void registerCorporate()  {
        System.out.println("\n===== REGISTER CORPORATE TAXPAYER =====");
        if (companyCount >= companies.length)  {
            System.out.println("Corporate taxpayer storage is full.");
            return;
        }
        try  {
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
            if (confirmation.equals("YES"))  {
                companies[companyCount] = company;
                companyCount++;
                System.out.println("Corporate taxpayer registered successfully!");
            }
            else  {
                System.out.println("Registration cancelled. No record was saved.");
            }
        }
        catch (ValidationException e)  {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }
    // REGISTER REVENUE OFFICER
    private static void registerRevenueOfficer()  {
        System.out.println("\n===== REGISTER REVENUE OFFICER =====");
        if (officerCount >= officers.length)  {
            System.out.println("Revenue officer storage is full.");
            return;
        }
        try  {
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
            if (confirmation.equals("YES"))  {
                officers[officerCount] = officer;
                officerCount++;
                System.out.println("Revenue officer registered successfully!");
            }
            else  {
                System.out.println("Registration cancelled. No record was saved.");
            }
        }
        catch (ValidationException e)  {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }
    // READ STAFF NUMBER AND CHECK DUPLICATES
    private static String readStaffNumber()  {
        while (true)  {
            String staffNumber =
                    readRequiredText("Staff number: ").toUpperCase();
            if (staffNumber.length() < 3)  {
                System.out.println("Staff number must contain at least 3 characters.");
                continue;
            }
            boolean duplicate = false;
            for (int i = 0; i < officerCount; i++)  {
                if (officers[i].getStaffNumber().equalsIgnoreCase(staffNumber))  {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate)  {
                System.out.println("This staff number is already registered.");
                continue;
            }
            return staffNumber;
        }
    }
    // READ OFFICER ACTIVE STATUS
    private static boolean readActiveStatus()  {
        while (true)  {
            System.out.print("Is the officer active? (YES/NO): ");
            String answer = INPUT.nextLine().trim();
            if (answer.equalsIgnoreCase("YES"))  {
                return true;
            }
            if (answer.equalsIgnoreCase("NO"))  {
                return false;
            }
            System.out.println("Please enter YES or NO.");
        }
    }
    // READ REQUIRED TEXT
    private static String readRequiredText(String message)  {
        while (true)  {
            System.out.print(message);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty())  {
                return value;
            }
            System.out.println("This field cannot be empty. Please try again.");
        }
    }
    // READ NAME
    private static String readName(String message)  {
        while (true)  {
            String value = readRequiredText(message);
            if (value.length() >= 2)  {
                return value;
            }
            System.out.println("Please enter at least 2 characters.");
        }
    }
    // SIMPLE VALIDATION HELPERS
    // These methods use loops and character checks instead of regular expressions.
    private static boolean hasOnlyDigits(String value, int requiredLength)  {
        if (value.length() != requiredLength)  {
            return false;
        }
        for (int i = 0; i < value.length(); i++)  {
            if (!Character.isDigit(value.charAt(i)))  {
                return false;
            }
        }
        return true;
    }
    private static boolean isValidPhoneNumber(String phone)  {
        int startIndex = 0;
        if (phone.startsWith("+"))  {
            startIndex = 1;
        }
        int digitCount = phone.length() - startIndex;
        if (digitCount < 10 || digitCount > 15)  {
            return false;
        }
        for (int i = startIndex; i < phone.length(); i++)  {
            if (!Character.isDigit(phone.charAt(i)))  {
                return false;
            }
        }
        return true;
    }
    private static boolean isValidEmail(String email)  {
        int atPosition = email.indexOf('@');
        int lastDotPosition = email.lastIndexOf('.');
        if (atPosition <= 0 || lastDotPosition <= atPosition + 1)  {
            return false;
        }
        if (lastDotPosition == email.length() - 1)  {
            return false;
        }
        if (email.contains(" "))  {
            return false;
        }
        return true;
    }
    private static boolean isValidCompanyRegistrationNumber(String value)  {
        if (value.length() < 5 || value.length() > 30)  {
            return false;
        }
        for (int i = 0; i < value.length(); i++)  {
            char character = value.charAt(i);
            boolean isUppercaseLetter = character >= 'A' && character <= 'Z';
            boolean isDigit = character >= '0' && character <= '9';
            boolean isHyphen = character == '-';
            if (!isUppercaseLetter && !isDigit && !isHyphen)  {
                return false;
            }
        }
        return true;
    }
    private static boolean isValidMoneyText(String value, boolean allowNegative)  {
        if (value.isEmpty())  {
            return false;
        }
        int startIndex = 0;
        if (allowNegative && value.charAt(0) == '-')  {
            startIndex = 1;
        }
        if (startIndex == value.length())  {
            return false;
        }
        int decimalPointCount = 0;
        int digitsBeforeDecimal = 0;
        int digitsAfterDecimal = 0;
        boolean decimalPointFound = false;
        for (int i = startIndex; i < value.length(); i++)  {
            char character = value.charAt(i);
            if (character == '.')  {
                decimalPointCount++;
                decimalPointFound = true;
                if (decimalPointCount > 1)  {
                    return false;
                }
            }
            else if (Character.isDigit(character))  {
                if (decimalPointFound)  {
                    digitsAfterDecimal++;
                }
                else {
                    digitsBeforeDecimal++;
                }
            }
            else  {
                return false;
            }
        }
        if (value.charAt(value.length() - 1) == '.')  {
            return false;
        }
        return digitsBeforeDecimal > 0 && digitsAfterDecimal <= 2;
    }
    // READ EMAIL
    private static String readEmail()  {
        while (true)  {
            System.out.print("Email: ");
            String email = INPUT.nextLine().trim();
            if (email.length() <= 120 &&
                    isValidEmail(email))  {
                return email;
            }
            System.out.println("Invalid email. Please enter a valid email address.");
        }
    }
    // READ PHONE NUMBER
    private static String readPhoneNumber()  {
        while (true)  {
            System.out.print("Phone number: ");
            String phone = INPUT.nextLine().trim();
            if (isValidPhoneNumber(phone))  {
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
            LocalDate latestDate)  {
        while (true)  {
            System.out.print(message);
            String value = INPUT.nextLine().trim();
            try  {
                LocalDate date = LocalDate.parse(value);
                if (earliestDate != null && date.isBefore(earliestDate))  {
                    System.out.println("Date cannot be before " + earliestDate + ".");
                    continue;
                }
                if (latestDate != null && date.isAfter(latestDate))  {
                    System.out.println("Date cannot be after " + latestDate + ".");
                    continue;
                }
                return date;
            }
            catch (DateTimeParseException e)  {
                System.out.println(
                        "Invalid date. Use YYYY-MM-DD, for example 2000-05-12."
                );
            }
        }
    }
    // READ TIN
    private static String readTin()  {
        while (true)  {
            System.out.print("TIN (9 digits): ");
            String tin = INPUT.nextLine().trim();
            if (!hasOnlyDigits(tin, 9))  {
                System.out.println("Invalid TIN. It must contain exactly 9 digits.");
                continue;
            }
            if (isTinAlreadyUsed(tin))  {
                System.out.println("This TIN is already registered. Enter another TIN.");
                continue;
            }
            return tin;
        }
    }
    // CHECK DUPLICATE TIN
    private static boolean isTinAlreadyUsed(String tin)  {
        for (int i = 0; i < individualCount; i++)  {
            if (individuals[i].getTin().equals(tin))  {
                return true;
            }
        }
        for (int i = 0; i < companyCount; i++)  {
            if (companies[i].getTin().equals(tin))  {
                return true;
            }
        }
        return false;
    }
    // READ NATIONAL ID
    private static String readNationalId()  {
        while (true)  {
            System.out.print("National ID (16 digits): ");
            String nationalId = INPUT.nextLine().trim();
            if (!hasOnlyDigits(nationalId, 16))  {
                System.out.println("Invalid National ID. It must contain exactly 16 digits.");
                continue;
            }
            boolean duplicate = false;
            for (int i = 0; i < individualCount; i++)  {
                if (individuals[i].getNationalId().equals(nationalId))  {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate)  {
                System.out.println("This National ID is already registered.");
                continue;
            }
            return nationalId;
        }
    }
    // READ COMPANY REGISTRATION NUMBER
    private static String readCompanyRegistrationNo()  {
        while (true)  {
            System.out.print("Company registration number: ");
            String registrationNo =
                    INPUT.nextLine().trim().toUpperCase();
            if (!isValidCompanyRegistrationNumber(registrationNo))  {
                System.out.println(
                        "Invalid registration number. Use 5-30 uppercase letters, digits, or hyphens."
                );
                continue;
            }
            boolean duplicate = false;
            for (int i = 0; i < companyCount; i++)  {
                if (companies[i].getCompanyRegistrationNo()
                        .equals(registrationNo))  {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate)  {
                System.out.println(
                        "This company registration number already exists. Enter another one."
                );
                continue;
            }
            return registrationNo;
        }
    }
    // READ TAXPAYER STATUS
    private static String readTaxpayerStatus()  {
        while (true)  {
            System.out.print("Taxpayer status (ACTIVE/INACTIVE/SUSPENDED): ");
            String status = INPUT.nextLine().trim().toUpperCase();
            if (status.equals("ACTIVE") ||
                    status.equals("INACTIVE") ||
                    status.equals("SUSPENDED"))  {
                return status;
            }
            System.out.println(
                    "Invalid status. Choose ACTIVE, INACTIVE, or SUSPENDED."
            );
        }
    }
    // READ MONEY
    private static BigDecimal readMoney(String message)  {
        while (true)  {
            System.out.print(message);
            String value = INPUT.nextLine().trim();
            try  {
                if (!isValidMoneyText(value, false))  {
                    System.out.println(
                            "Invalid amount. Use digits with a maximum of 2 decimal places."
                    );
                    continue;
                }
                BigDecimal amount = new BigDecimal(value);
                BigDecimal maximum =
                        new BigDecimal("999999999999.99");
                if (amount.compareTo(maximum) > 0)  {
                    System.out.println("Amount exceeds the maximum allowed value.");
                    continue;
                }
                return amount;
            }
            catch (NumberFormatException e)  {
                System.out.println("Invalid amount. Please try again.");
            }
        }
    }
    // READ RESIDENT STATUS
    private static boolean readResidentStatus()  {
        while (true)  {
            System.out.print("Is the taxpayer a resident? (YES/NO): ");
            String answer = INPUT.nextLine().trim();
            if (answer.equalsIgnoreCase("YES"))  {
                return true;
            }
            if (answer.equalsIgnoreCase("NO"))  {
                return false;
            }
            System.out.println("Please enter YES or NO.");
        }
    }
    // READ YES OR NO
    private static String readYesOrNo(String message)  {
        while (true)  {
            System.out.print(message);
            String answer = INPUT.nextLine().trim().toUpperCase();
            if (answer.equals("YES") || answer.equals("NO"))  {
                return answer;
            }
            System.out.println("Please enter YES or NO.");
        }
    }
    // OPTION 4: REGISTER TAX TYPE
    private static void registerTaxType()  {
        if (taxTypeCount >= taxTypes.length)  {
            System.out.println("Tax type storage is full.");
            return;
        }
        String id = readRequiredText("Tax type ID: ");
        String code = readRequiredText("Tax code: ").toUpperCase();
        for (int i = 0; i <taxTypeCount;i++) if (taxTypes[i].getTaxCode().equalsIgnoreCase(code) || taxTypes[i].getTaxTypeId().equalsIgnoreCase(id))  {
            System.out.println("Tax type ID or code already exists.");
            return;
        }
        String name = readName("Tax name: ");
        BigDecimal rate = readRate("Tax rate (0-100): ");
        String frequency = readChoice("Filing frequency (MONTHLY/QUARTERLY/ANNUAL): ", "MONTHLY", "QUARTERLY", "ANNUAL");
        boolean active = readYesOrNo("Is this tax type active? (YES/NO): ").equals("YES");
        try  {
            TaxType t = new TaxType(id,code,name,rate,frequency,active);
            t.validate();
            t.printDetails();
            if (readYesOrNo("Save tax type? (YES/NO): ").equals("YES"))  {
                taxTypes[taxTypeCount++]=t;
                System.out.println("Tax type saved.");
            }
        }
        catch (ValidationException e)  {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 5: CREATE OBLIGATION
    private static void createObligation()  {
        if (obligationCount >= obligations.length)  {
            System.out.println("Obligation storage is full.");
            return;
        }
        RegisteredTaxpayer taxpayer = chooseTaxpayer();
        if (taxpayer == null) return;
        if (!taxpayer.isActive())  {
            System.out.println("Only active taxpayers can receive obligations.");
            return;
        }
        TaxType type = chooseTaxType();
        if (type == null) return;
        if (!type.isActive())  {
            System.out.println("Selected tax type is inactive.");
            return;
        }
        String id = readRequiredText("Obligation ID: ");
        if (findObligation(id)!=null)  {
            System.out.println("Obligation ID already exists.");
            return;
        }
        LocalDate start=readDate("Period start (YYYY-MM-DD): ",null,LocalDate.now());
        LocalDate end=readDate("Period end (YYYY-MM-DD): ",start,LocalDate.now());
        LocalDate due=readDate("Due date (YYYY-MM-DD): ",end,null);
        for (int i = 0; i <obligationCount;i++)  {
            TaxObligation o=obligations[i];
            if (o.getTaxpayer().getTin().equals(taxpayer.getTin()) && o.getTaxType().getTaxCode().equals(type.getTaxCode()) && !end.isBefore(o.getPeriodStart()) && !start.isAfter(o.getPeriodEnd()))  {
                System.out.println("This period overlaps an existing obligation for the same taxpayer and tax type.");
                return;
            }
        }
        try  {
            TaxObligation o=new TaxObligation(id,taxpayer,type,start,end,due);
            o.validate();
            o.printDetails();
            if (readYesOrNo("Save obligation? (YES/NO): ").equals("YES")) {
                obligations[obligationCount++]=o;
                System.out.println("Obligation saved.");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 6: FILE DECLARATION
    private static void fileDeclaration()  {
        if (declarationCount>=declarations.length) {
            System.out.println("Declaration storage is full.");
            return;
        }
        TaxObligation o=chooseObligation();
        if (o==null)return;
        for (int i = 0; i <declarationCount;i++) if (declarations[i].getObligation()==o && !"REJECTED".equals(declarations[i].getStatus()))  {
            System.out.println("An active declaration already exists for this obligation.");
            return;
        }
        String id=readRequiredText("Declaration ID: ");
        if (findDeclaration(id)!=null) {
            System.out.println("Declaration ID already exists.");
            return;
        }
        LocalDate filing=readDate("Filing date (YYYY-MM-DD): ",o.getPeriodStart(),LocalDate.now());
        BigDecimal taxable=readMoney("Taxable amount: ");
        BigDecimal expected=taxable.multiply(o.getTaxType().getRate()).divide(new BigDecimal("100"),2,java.math.RoundingMode.HALF_UP);
        System.out.println("Expected tax based on tax type rate: "+expected);
        BigDecimal declared=readMoney("Declared tax: ");
        if (declared.subtract(expected).abs().compareTo(new BigDecimal("0.01"))>0) {
            System.out.println("Declared tax does not match expected tax. Declaration not saved.");
            return;
        }
        String status=filing.isAfter(o.getDueDate())?"LATE":"SUBMITTED";
        try {
            TaxDeclaration d=new TaxDeclaration(id,o,filing,taxable,declared,status);
            d.validate();
            d.printDetails();
            if (readYesOrNo("Save declaration? (YES/NO): ").equals("YES")) {
                declarations[declarationCount++]=d;
                System.out.println("Declaration saved as "+status+".");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 7: ASSESS DECLARATION
    private static void assessDeclaration()  {
        if (assessmentCount>=assessments.length) {
            System.out.println("Assessment storage is full.");
            return;
        }
        TaxDeclaration d=chooseDeclaration();
        if (d==null)return;
        if ("REJECTED".equals(d.getStatus())) {
            System.out.println("Rejected declarations cannot be assessed.");
            return;
        }
        for (int i = 0; i <assessmentCount;i++)if (assessments[i].getDeclaration()==d && !"CANCELLED".equals(assessments[i].getStatus())) {
            System.out.println("An active assessment already exists.");
            return;
        }
        String id=readRequiredText("Assessment ID: ");
        if (findAssessment(id)!=null) {
            System.out.println("Assessment ID already exists.");
            return;
        }
        BigDecimal assessed=readMoney("Assessed tax: ");
        System.out.println("Use zero adjustment unless an authorized adjustment is documented.");
        BigDecimal adjustment=readSignedMoney("Adjustment amount (+/-): ");
        LocalDate date=readDate("Assessment date (YYYY-MM-DD): ",d.getFilingDate(),LocalDate.now());
        try {
            TaxAssessment a=new TaxAssessment(id,d,assessed,adjustment,date,"DRAFT");
            a.validate();
            a.printDetails();
            if (readYesOrNo("Save draft assessment? (YES/NO): ").equals("YES")) {
                assessments[assessmentCount++]=a;
                System.out.println("Draft assessment saved.");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 8: CONFIRM ASSESSMENT
    private static void confirmAssessment()  {
        TaxAssessment a=chooseAssessment();
        if (a==null)return;
        if (!"DRAFT".equals(a.getStatus())) {
            System.out.println("Only DRAFT assessments can be confirmed.");
            return;
        }
        try {
            TaxAssessment confirmed=new TaxAssessment(a.getAssessmentId(),a.getDeclaration(),a.getAssessedTax(),a.getAdjustmentAmount(),a.getAssessmentDate(),"CONFIRMED");
            confirmed.validate();
            if (readYesOrNo("Confirm assessment of "+confirmed.calculateAssessmentTotal()+"? (YES/NO): ").equals("YES")) {
                replaceAssessment(a,confirmed);
                TaxDeclaration oldDeclaration=a.getDeclaration();
                TaxDeclaration approvedDeclaration=new TaxDeclaration(oldDeclaration.getDeclarationId(),oldDeclaration.getObligation(),oldDeclaration.getFilingDate(),oldDeclaration.getTaxableAmount(),oldDeclaration.getDeclaredTax(),"APPROVED");
                try {
                    approvedDeclaration.validate();
                    for (int i = 0; i <declarationCount;i++)if (declarations[i]==oldDeclaration)declarations[i]=approvedDeclaration;
                    System.out.println("Assessment confirmed and declaration marked APPROVED.");
                }
                catch(ValidationException ex) {
                    System.out.println("Assessment confirmed; declaration status could not be updated: "+ex.getMessage());
                }
            }
            else System.out.println("No changes made.");
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 9: VIEW ALL RECORDS
    private static void viewAllRecords()  {
        System.out.println("\n--- INDIVIDUAL TAXPAYERS ---");
        for (int i = 0; i <individualCount;i++)System.out.println(individuals[i].getSummary());
        System.out.println("\n--- CORPORATE TAXPAYERS ---");
        for (int i = 0; i <companyCount;i++)System.out.println(companies[i].getSummary());
        System.out.println("\n--- REVENUE OFFICERS ---");
        for (int i = 0; i <officerCount;i++)System.out.println(officers[i].getSummary());
        printSummaries("TAX TYPES",taxTypes,taxTypeCount);
        printSummaries("OBLIGATIONS",obligations,obligationCount);
        printSummaries("DECLARATIONS",declarations,declarationCount);
        printSummaries("ASSESSMENTS",assessments,assessmentCount);
        printSummaries("PAYMENTS",payments,paymentCount);
        printSummaries("PENALTIES",penalties,penaltyCount);
        printSummaries("REFUNDS",refunds,refundCount);
        printSummaries("CLEARANCES",clearances,clearanceCount);
        if (totalRecords()==0)System.out.println("No records have been saved yet.");
    }
    // OPTION 10
    private static void viewDeclarationHistory() {
        if (declarationCount==0) {
            System.out.println("No declarations found.");
            return;
        }
        for (int i = 0; i <declarationCount;i++) {
            System.out.println("----------------");
            declarations[i].printDetails();
        }
    }
    // OPTION 11
    private static void viewAssessmentHistory() {
        if (assessmentCount==0) {
            System.out.println("No assessments found.");
            return;
        }
        for (int i = 0; i <assessmentCount;i++) {
            System.out.println("----------------");
            assessments[i].printDetails();
        }
    }
    // OPTION 12: RECORD PAYMENT
    private static void recordPayment()  {
        if (paymentCount>=payments.length) {
            System.out.println("Payment storage is full.");
            return;
        }
        TaxAssessment a=chooseAssessment();
        if (a==null)return;
        if (!"CONFIRMED".equals(a.getStatus())) {
            System.out.println("Payments require a CONFIRMED assessment.");
            return;
        }
        BigDecimal balance=balanceForAssessment(a);
        System.out.println("Outstanding balance: "+balance);
        if (balance.compareTo(BigDecimal.ZERO)<=0) {
            System.out.println("This assessment has no outstanding balance.");
            return;
        }
        String id=readRequiredText("Payment ID: ");
        if (findPayment(id)!=null) {
            System.out.println("Payment ID already exists.");
            return;
        }
        String ref=readRequiredText("Payment reference: ");
        for (int i = 0; i <paymentCount;i++)if (payments[i].getPaymentReference().equalsIgnoreCase(ref)) {
            System.out.println("Payment reference already exists.");
            return;
        }
        BigDecimal amount=readMoney("Payment amount: ");
        if (amount.compareTo(BigDecimal.ZERO)<=0||amount.compareTo(balance)>0) {
            System.out.println("Payment must be positive and cannot exceed outstanding balance.");
            return;
        }
        LocalDate date=readDate("Payment date (YYYY-MM-DD): ",a.getAssessmentDate(),LocalDate.now());
        String method=readChoice("Method (CASH/BANK_TRANSFER/MOBILE_MONEY/CARD): ","CASH","BANK_TRANSFER","MOBILE_MONEY","CARD");
        try {
            TaxPayment payment=new TaxPayment(id,a,ref,amount,date,method);
            payment.validate();
            payment.printDetails();
            if (readYesOrNo("Save payment? (YES/NO): ").equals("YES")) {
                payments[paymentCount++]=payment;
                System.out.println("Payment recorded. Remaining balance: "+balanceForAssessment(a));
            }
            else System.out.println("Payment cancelled; balance unchanged.");
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 13: PENALTY
    private static void recordPenalty()  {
        if (penaltyCount>=penalties.length) {
            System.out.println("Penalty storage is full.");
            return;
        }
        TaxObligation o=chooseObligation();
        if (o==null)return;
        if (!LocalDate.now().isAfter(o.getDueDate())) {
            System.out.println("This obligation is not overdue.");
            return;
        }
        for (int i = 0; i <penaltyCount;i++)if (penalties[i].getObligation()==o && penalties[i].getPenaltyType().equalsIgnoreCase("LATE_FILING")) {
            System.out.println("A late-filing penalty already exists for this obligation.");
            return;
        }
        TaxDeclaration d=null;
        for (int i = 0; i <declarationCount;i++)if (declarations[i].getObligation()==o) {
            d=declarations[i];
            break;
        }
        if (d==null||!d.getFilingDate().isAfter(o.getDueDate())) {
            System.out.println("No late declaration was found for this obligation.");
            return;
        }
        BigDecimal base=d.getDeclaredTax();
        BigDecimal rate=new BigDecimal("5.00");
        String id=readRequiredText("Penalty ID: ");
        if (findPenalty(id)!=null) {
            System.out.println("Penalty ID already exists.");
            return;
        }
        BigDecimal amount=base.multiply(rate).divide(new BigDecimal("100"),2,java.math.RoundingMode.HALF_UP);
        try {
            Penalty p=new Penalty(id,o,"LATE_FILING",base,rate,amount);
            p.validate();
            p.printDetails();
            if (readYesOrNo("Save penalty? (YES/NO): ").equals("YES")) {
                penalties[penaltyCount++]=p;
                System.out.println("Penalty saved.");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 14: REQUEST / APPROVE / PAY REFUND
    private static void manageRefund()  {
        System.out.println("1. Request refund\n2. Approve/reject refund\n3. Mark approved refund as PAID");
        int choice=readInt("Choose: ");
        if (choice==1) {
            requestRefund();
            return;
        }
        if (choice==2) {
            decideRefund();
            return;
        }
        if (choice==3) {
            markRefundPaid();
            return;
        }
        System.out.println("Invalid choice.");
    }
    private static void requestRefund() {
        if (refundCount>=refunds.length) {
            System.out.println("Refund storage is full.");
            return;
        }
        RegisteredTaxpayer taxpayer=chooseTaxpayer();
        if (taxpayer==null)return;
        TaxAssessment a=chooseAssessment();
        if (a==null)return;
        if (!"CONFIRMED".equals(a.getStatus())||!a.getDeclaration().getObligation().getTaxpayer().getTin().equals(taxpayer.getTin())) {
            System.out.println("Choose a confirmed assessment belonging to this taxpayer.");
            return;
        }
        BigDecimal paid=paidForAssessment(a);
        BigDecimal due=a.calculateAssessmentTotal().add(penaltiesForObligation(a.getDeclaration().getObligation()));
        BigDecimal over=paid.subtract(due);
        if (over.compareTo(BigDecimal.ZERO)<=0) {
            System.out.println("No verified overpayment exists. Payments: "+paid+", assessment and penalties: "+due);
            return;
        }
        for (int i = 0; i <refundCount;i++)if (refunds[i].getAssessment()==a&&"PENDING".equals(refunds[i].getStatus())) {
            System.out.println("A pending refund already exists for this assessment.");
            return;
        }
        String id=readRequiredText("Refund ID: ");
        if (findRefund(id)!=null) {
            System.out.println("Refund ID already exists.");
            return;
        }
        BigDecimal amount=readMoney("Requested amount (maximum "+over+"): ");
        if (amount.compareTo(BigDecimal.ZERO)<=0||amount.compareTo(over)>0) {
            System.out.println("Requested amount exceeds verified overpayment.");
            return;
        }
        try {
            TaxRefund r=new TaxRefund(id,taxpayer,a,amount,LocalDate.now(),"PENDING");
            r.validate();
            r.printDetails();
            if (readYesOrNo("Save refund request? (YES/NO): ").equals("YES")) {
                refunds[refundCount++]=r;
                System.out.println("Refund request saved as PENDING.");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void decideRefund() {
        TaxRefund r=chooseRefund();
        if (r==null)return;
        if (!"PENDING".equals(r.getStatus())) {
            System.out.println("Only pending refunds can be decided.");
            return;
        }
        RevenueOfficer officer=chooseOfficer();
        if (officer==null)return;
        if (!officer.isActive()) {
            System.out.println("Officer is inactive.");
            return;
        }
        if (r.getRequestedAmount().compareTo(officer.getApprovalLimit())>0) {
            System.out.println("Officer approval limit is too low.");
            return;
        }
        String status=readChoice("Decision (APPROVED/REJECTED): ","APPROVED","REJECTED");
        TaxRefund updated=new TaxRefund(r.getRefundId(),r.getTaxpayer(),r.getAssessment(),r.getRequestedAmount(),r.getRequestDate(),status);
        try {
            updated.validate();
            if (readYesOrNo("Save decision? (YES/NO): ").equals("YES")) {
                replaceRefund(r,updated);
                System.out.println("Refund status changed to "+status+".");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void markRefundPaid() {
        TaxRefund r=chooseRefund();
        if (r==null)return;
        if (!"APPROVED".equals(r.getStatus())) {
            System.out.println("Only approved refunds can be marked PAID.");
            return;
        }
        TaxRefund paid=new TaxRefund(r.getRefundId(),r.getTaxpayer(),r.getAssessment(),r.getRequestedAmount(),r.getRequestDate(),"PAID");
        try {
            paid.validate();
            if (readYesOrNo("Confirm refund payment? (YES/NO): ").equals("YES")) {
                replaceRefund(r,paid);
                System.out.println("Refund marked PAID.");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 15: TAX CLEARANCE
    private static void manageClearance() {
        System.out.println("1. Request clearance\n2. Approve/reject clearance");
        int c=readInt("Choose: ");
        if (c==1)requestClearance();
        else if (c==2)decideClearance();
        else System.out.println("Invalid choice.");
    }
    private static void requestClearance() {
        if (clearanceCount>=clearances.length) {
            System.out.println("Clearance storage is full.");
            return;
        }
        RegisteredTaxpayer t=chooseTaxpayer();
        if (t==null)return;
        if (!t.isActive()) {
            System.out.println("Taxpayer is inactive.");
            return;
        }
        for (int i = 0; i <clearanceCount;i++)if (clearances[i].getTaxpayer().getTin().equals(t.getTin())&&"PENDING".equals(clearances[i].getStatus())) {
            System.out.println("A pending clearance request already exists.");
            return;
        }
        if (hasOutstandingForTaxpayer(t)) {
            System.out.println("Clearance denied: taxpayer has overdue unpaid obligations.");
            return;
        }
        if (hasUnresolvedDeclaration(t)) {
            System.out.println("Clearance denied: taxpayer has unresolved declarations.");
            return;
        }
        String id=readRequiredText("Clearance ID: ");
        if (findClearance(id)!=null) {
            System.out.println("Clearance ID already exists.");
            return;
        }
        LocalDate request=LocalDate.now();
        LocalDate expiry=readDate("Expiry date (YYYY-MM-DD): ",request.plusDays(1),null);
        try {
            TaxClearance c=new TaxClearance(id,t,request,expiry,"PENDING",null);
            c.validate();
            c.printDetails();
            if (readYesOrNo("Save clearance request? (YES/NO): ").equals("YES")) {
                clearances[clearanceCount++]=c;
                System.out.println("Clearance request saved.");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void decideClearance() {
        TaxClearance c=chooseClearance();
        if (c==null)return;
        if (!"PENDING".equals(c.getStatus())) {
            System.out.println("Only pending clearance requests can be decided.");
            return;
        }
        RevenueOfficer officer=chooseOfficer();
        if (officer==null)return;
        if (!officer.isActive()) {
            System.out.println("Officer is inactive.");
            return;
        }
        if (hasOutstandingForTaxpayer(c.getTaxpayer())||hasUnresolvedDeclaration(c.getTaxpayer())) {
            System.out.println("Taxpayer no longer meets clearance requirements.");
            return;
        }
        String status=readChoice("Decision (APPROVED/REJECTED): ","APPROVED","REJECTED");
        TaxClearance updated=new TaxClearance(c.getClearanceId(),c.getTaxpayer(),c.getRequestDate(),c.getExpiryDate(),status,"APPROVED".equals(status)?officer:null);
        try {
            updated.validate();
            if (readYesOrNo("Save decision? (YES/NO): ").equals("YES")) {
                replaceClearance(c,updated);
                System.out.println("Clearance status: "+status);
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    // OPTION 16: SEARCH
    private static void searchRecord() {
        String key=readRequiredText("Enter record ID or TIN: ");
        boolean found=false;
        for (int i = 0; i <individualCount;i++)if (individuals[i].getPartyId().equalsIgnoreCase(key)||individuals[i].getTin().equals(key)) {
            individuals[i].printDetails();
            found=true;
        }
        for (int i = 0; i <companyCount;i++)if (companies[i].getPartyId().equalsIgnoreCase(key)||companies[i].getTin().equals(key)) {
            companies[i].printDetails();
            found=true;
        }
        for (int i = 0; i <officerCount;i++)if (officers[i].getPartyId().equalsIgnoreCase(key)||officers[i].getStaffNumber().equalsIgnoreCase(key)) {
            officers[i].printDetails();
            found=true;
        }
        for (int i = 0; i <taxTypeCount;i++)if (matches(taxTypes[i],key)) {
            taxTypes[i].printDetails();
            found=true;
        }
        for (int i = 0; i <obligationCount;i++)if (matches(obligations[i],key)) {
            obligations[i].printDetails();
            found=true;
        }
        for (int i = 0; i <declarationCount;i++)if (matches(declarations[i],key)) {
            declarations[i].printDetails();
            found=true;
        }
        for (int i = 0; i <assessmentCount;i++)if (matches(assessments[i],key)) {
            assessments[i].printDetails();
            found=true;
        }
        for (int i = 0; i <paymentCount;i++)if (matches(payments[i],key)||payments[i].getPaymentReference().equalsIgnoreCase(key)) {
            payments[i].printDetails();
            found=true;
        }
        for (int i = 0; i <penaltyCount;i++)if (matches(penalties[i],key)) {
            penalties[i].printDetails();
            found=true;
        }
        for (int i = 0; i <refundCount;i++)if (matches(refunds[i],key)) {
            refunds[i].printDetails();
            found=true;
        }
        for (int i = 0; i <clearanceCount;i++)if (matches(clearances[i],key)) {
            clearances[i].printDetails();
            found=true;
        }
        if (!found)System.out.println("No matching record found.");
    }
    // OPTION 17: UPDATE ELIGIBLE RECORD
    private static void updateEligibleRecord() {
        System.out.println("1. Update taxpayer status\n2. Correct a confirmed assessment");
        int choice=readInt("Choose update type: ");
        if (choice==1) {
            updateTaxpayerStatus();
            return;
        }
        if (choice==2) {
            correctConfirmedAssessment();
            return;
        }
        System.out.println("Invalid choice.");
    }
    private static void updateTaxpayerStatus() {
        RegisteredTaxpayer t=chooseTaxpayer();
        if (t==null)return;
        String status=readChoice("New taxpayer status (ACTIVE/INACTIVE/SUSPENDED): ","ACTIVE","INACTIVE","SUSPENDED");
        try {
            RegisteredTaxpayer updated;
            if (t instanceof IndividualTaxpayer) {
                IndividualTaxpayer x=(IndividualTaxpayer)t;
                updated=new IndividualTaxpayer(x.getPartyId(),x.getFirstName(),x.getLastName(),x.getEmail(),x.getPhoneNumber(),x.getDateOfBirth(),x.getTin(),x.getRegistrationDate(),status,x.getDistrict(),x.getSector(),x.getTaxOffice(),x.getNationalId(),x.getOccupation(),x.getBusinessName(),x.getBusinessStartDate(),x.getAnnualTurnover(),x.isResident());
            }
            else {
                CorporateTaxpayer x=(CorporateTaxpayer)t;
                updated=new CorporateTaxpayer(x.getPartyId(),x.getFirstName(),x.getLastName(),x.getEmail(),x.getPhoneNumber(),x.getDateOfBirth(),x.getTin(),x.getRegistrationDate(),status,x.getDistrict(),x.getSector(),x.getTaxOffice(),x.getCompanyRegistrationNo(),x.getLegalName(),x.getIncorporationDate(),x.getBusinessSector(),x.getAuthorizedRepresentative(),x.getAnnualTurnover());
            }
            updated.validate();
            if (readYesOrNo("Save updated taxpayer? (YES/NO): ").equals("YES")) {
                if (t instanceof IndividualTaxpayer) {
                    for (int i = 0; i <individualCount;i++)if (individuals[i]==t)individuals[i]=(IndividualTaxpayer)updated;
                }
                else {
                    for (int i = 0; i <companyCount;i++)if (companies[i]==t)companies[i]=(CorporateTaxpayer)updated;
                }
                System.out.println("Taxpayer status updated.");
            }
        }
        catch(ValidationException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void correctConfirmedAssessment() {
        TaxAssessment old=chooseAssessment();
        if (old==null)return;
        if (!"CONFIRMED".equals(old.getStatus())) {
            System.out.println("Only confirmed assessments can be corrected.");
            return;
        }
        System.out.println("Enter the corrected assessment figures. A lower corrected total may reveal an overpayment eligible for refund.");
        BigDecimal assessed=readMoney("Corrected assessed tax: ");
        BigDecimal adjustment=readSignedMoney("Documented adjustment amount (+/-): ");
        String reason=readRequiredText("Reason for correction: ");
        TaxAssessment replacement=new TaxAssessment(old.getAssessmentId(),old.getDeclaration(),assessed,adjustment,old.getAssessmentDate(),"CONFIRMED");
        try {
            replacement.validate();
            if (readYesOrNo("Apply correction ("+reason+")? (YES/NO): ").equals("YES")) {
                replaceAssessment(old,replacement);
                for (int i = 0; i <paymentCount;i++)if (payments[i].getAssessment()==old) {
                    TaxPayment p=payments[i];
                    payments[i]=new TaxPayment(p.getPaymentId(),replacement,p.getPaymentReference(),p.getAmount(),p.getPaymentDate(),p.getPaymentMethod());
                }
                System.out.println("Assessment corrected. Recalculated balance: "+balanceForAssessment(replacement));
            }
        }
        catch(ValidationException e) {
            System.out.println("Correction rejected: "+e.getMessage());
        }
    }
    // OPTION 18: TAXPAYER STATEMENT
    private static void viewTaxpayerStatement() {
        RegisteredTaxpayer t=chooseTaxpayer();
        if (t==null)return;
        System.out.println("\n===== TAXPAYER STATEMENT =====");
        System.out.println(t.getDisplayName()+" | TIN: "+t.getTin()+" | Status: "+t.getTaxpayerStatus());
        BigDecimal totalDue=BigDecimal.ZERO,totalPaid=BigDecimal.ZERO;
        for (int i = 0; i <obligationCount;i++)if (obligations[i].getTaxpayer().getTin().equals(t.getTin())) {
            TaxObligation o=obligations[i];
            System.out.println("Obligation "+o.getObligationId()+" | "+o.getTaxType().getTaxName()+" | "+o.getPeriodStart()+" to "+o.getPeriodEnd());
            for (int j = 0; j <assessmentCount;j++)if (assessments[j].getDeclaration().getObligation()==o) {
                TaxAssessment a=assessments[j];
                BigDecimal due=a.calculateAssessmentTotal().add(penaltiesForObligation(o));
                BigDecimal paid=paidForAssessment(a);
                totalDue=totalDue.add(due);
                totalPaid=totalPaid.add(paid);
                System.out.println(" Assessment "+a.getAssessmentId()+" ["+a.getStatus()+"] due="+due+", paid="+paid+", balance="+due.subtract(paid));
            }
        }
        System.out.println("Total assessed incl. penalties: "+totalDue);
        System.out.println("Total paid: "+totalPaid);
        System.out.println("Net balance: "+totalDue.subtract(totalPaid));
    }
    // OPTION 19: OUTSTANDING BALANCES
    private static void viewOutstandingBalances() {
        boolean any=false;
        for (int i = 0; i <assessmentCount;i++) {
            TaxAssessment a=assessments[i];
            if ("CONFIRMED".equals(a.getStatus())) {
                BigDecimal b=balanceForAssessment(a);
                if (b.compareTo(BigDecimal.ZERO)>0) {
                    System.out.println(a.getAssessmentId()+" | "+a.getDeclaration().getObligation().getTaxpayer().getDisplayName()+" | "+b);
                    any=true;
                }
            }
        }
        if (!any)System.out.println("No outstanding confirmed assessment balances.");
    }
    // OPTION 20: REPORTS
    private static void viewTaxReports() {
        BigDecimal declared=BigDecimal.ZERO,assessed=BigDecimal.ZERO,collected=BigDecimal.ZERO,penaltyTotal=BigDecimal.ZERO,refundTotal=BigDecimal.ZERO;
        for (int i = 0; i <declarationCount;i++)declared=declared.add(declarations[i].getDeclaredTax());
        for (int i = 0; i <assessmentCount;i++)if (!"CANCELLED".equals(assessments[i].getStatus()))assessed=assessed.add(assessments[i].calculateAssessmentTotal());
        for (int i = 0; i <paymentCount;i++)collected=collected.add(payments[i].getAmount());
        for (int i = 0; i <penaltyCount;i++)penaltyTotal=penaltyTotal.add(penalties[i].getPenaltyAmount());
        for (int i = 0; i <refundCount;i++)if ("PAID".equals(refunds[i].getStatus()))refundTotal=refundTotal.add(refunds[i].getRequestedAmount());
        System.out.println("\n===== TAMS SUMMARY REPORT =====");
        System.out.println("Individual taxpayers: "+individualCount);
        System.out.println("Corporate taxpayers: "+companyCount);
        System.out.println("Revenue officers: "+officerCount);
        System.out.println("Tax types: "+taxTypeCount);
        System.out.println("Obligations: "+obligationCount);
        System.out.println("Declarations: "+declarationCount);
        System.out.println("Assessments: "+assessmentCount);
        System.out.println("Declared tax: "+declared);
        System.out.println("Assessed tax: "+assessed);
        System.out.println("Payments collected: "+collected);
        System.out.println("Penalties recorded: "+penaltyTotal);
        System.out.println("Refunds paid: "+refundTotal);
        System.out.println("Outstanding balance: "+allOutstandingBalances());
    }
    // OPTION 21: POLYMORPHISM
    private static void demonstratePolymorphism() {
        System.out.println("\n--- TaxParty[] polymorphism ---");
        TaxParty[] parties=new TaxParty[individualCount+companyCount+officerCount];
        int n=0;
        for (int i = 0; i <individualCount;i++)parties[n++]=individuals[i];
        for (int i = 0; i <companyCount;i++)parties[n++]=companies[i];
        for (int i = 0; i <officerCount;i++)parties[n++]=officers[i];
        for (int i = 0; i <n;i++)System.out.println(parties[i].getSummary()+" | active="+parties[i].isActive());
        System.out.println("\n--- Identifiable[] polymorphism ---");
        Identifiable[] records=new Identifiable[taxTypeCount+obligationCount+declarationCount+assessmentCount+paymentCount+penaltyCount+refundCount+clearanceCount];
        n=0;
        for (int i = 0; i <taxTypeCount;i++)records[n++]=taxTypes[i];
        for (int i = 0; i <obligationCount;i++)records[n++]=obligations[i];
        for (int i = 0; i <declarationCount;i++)records[n++]=declarations[i];
        for (int i = 0; i <assessmentCount;i++)records[n++]=assessments[i];
        for (int i = 0; i <paymentCount;i++)records[n++]=payments[i];
        for (int i = 0; i <penaltyCount;i++)records[n++]=penalties[i];
        for (int i = 0; i <refundCount;i++)records[n++]=refunds[i];
        for (int i = 0; i <clearanceCount;i++)records[n++]=clearances[i];
        for (int i = 0; i <n;i++)System.out.println(records[i].getId()+" | "+records[i].getDisplayName()+" | active="+records[i].isActive());
        if (n==0&&parties.length==0)System.out.println("Register records first to demonstrate polymorphism.");
    }
    // SHARED LOOKUP AND INPUT HELPERS
    private static RegisteredTaxpayer chooseTaxpayer() {
        int total=individualCount+companyCount;
        if (total==0) {
            System.out.println("Register a taxpayer first.");
            return null;
        }
        System.out.println("Select taxpayer:");
        int k=1;
        for (int i = 0; i <individualCount;i++)System.out.println((k++)+". "+individuals[i].getDisplayName()+" | TIN "+individuals[i].getTin());
        for (int i = 0; i <companyCount;i++)System.out.println((k++)+". "+companies[i].getDisplayName()+" | TIN "+companies[i].getTin());
        int c=readInt("Choice: ");
        if (c<1||c>total) {
            System.out.println("Invalid taxpayer choice.");
            return null;
        }
        return c<=individualCount?individuals[c-1]:companies[c-individualCount-1];
    }
    private static TaxType chooseTaxType() {
        if (taxTypeCount==0) {
            System.out.println("Register a tax type first.");
            return null;
        }
        for (int i = 0; i <taxTypeCount;i++)System.out.println((i+1)+". "+taxTypes[i].getTaxCode()+" - "+taxTypes[i].getTaxName()+" ("+taxTypes[i].getRate()+"%)");
        int c=readInt("Tax type choice: ");
        if (c<1||c>taxTypeCount) {
            System.out.println("Invalid choice.");
            return null;
        }
        return taxTypes[c-1];
    }
    private static TaxObligation chooseObligation() {
        if (obligationCount==0) {
            System.out.println("Create an obligation first.");
            return null;
        }
        for (int i = 0; i <obligationCount;i++)System.out.println((i+1)+". "+obligations[i].getObligationId()+" | "+obligations[i].getTaxpayer().getDisplayName()+" | "+obligations[i].getTaxType().getTaxName());
        int c=readInt("Obligation choice: ");
        if (c<1||c>obligationCount) {
            System.out.println("Invalid choice.");
            return null;
        }
        return obligations[c-1];
    }
    private static TaxDeclaration chooseDeclaration() {
        if (declarationCount==0) {
            System.out.println("No declarations available.");
            return null;
        }
        for (int i = 0; i <declarationCount;i++)System.out.println((i+1)+". "+declarations[i].getDeclarationId()+" | "+declarations[i].getStatus());
        int c=readInt("Declaration choice: ");
        if (c<1||c>declarationCount) {
            System.out.println("Invalid choice.");
            return null;
        }
        return declarations[c-1];
    }
    private static TaxAssessment chooseAssessment() {
        if (assessmentCount==0) {
            System.out.println("No assessments available.");
            return null;
        }
        for (int i = 0; i <assessmentCount;i++)System.out.println((i+1)+". "+assessments[i].getAssessmentId()+" | "+assessments[i].getStatus()+" | total "+assessments[i].calculateAssessmentTotal());
        int c=readInt("Assessment choice: ");
        if (c<1||c>assessmentCount) {
            System.out.println("Invalid choice.");
            return null;
        }
        return assessments[c-1];
    }
    private static RevenueOfficer chooseOfficer() {
        if (officerCount==0) {
            System.out.println("Register a revenue officer first.");
            return null;
        }
        for (int i = 0; i <officerCount;i++)System.out.println((i+1)+". "+officers[i].getDisplayName()+" | "+officers[i].getStaffNumber()+" | active="+officers[i].isActive()+" | limit="+officers[i].getApprovalLimit());
        int c=readInt("Officer choice: ");
        if (c<1||c>officerCount) {
            System.out.println("Invalid choice.");
            return null;
        }
        return officers[c-1];
    }
    private static TaxRefund chooseRefund() {
        if (refundCount==0) {
            System.out.println("No refund requests.");
            return null;
        }
        for (int i = 0; i <refundCount;i++)System.out.println((i+1)+". "+refunds[i].getRefundId()+" | "+refunds[i].getStatus()+" | "+refunds[i].getRequestedAmount());
        int c=readInt("Refund choice: ");
        if (c<1||c>refundCount) {
            System.out.println("Invalid choice.");
            return null;
        }
        return refunds[c-1];
    }
    private static TaxClearance chooseClearance() {
        if (clearanceCount==0) {
            System.out.println("No clearance requests.");
            return null;
        }
        for (int i = 0; i <clearanceCount;i++)System.out.println((i+1)+". "+clearances[i].getClearanceId()+" | "+clearances[i].getStatus());
        int c=readInt("Clearance choice: ");
        if (c<1||c>clearanceCount) {
            System.out.println("Invalid choice.");
            return null;
        }
        return clearances[c-1];
    }
    private static BigDecimal paidForAssessment(TaxAssessment a) {
        BigDecimal total=BigDecimal.ZERO;
        for (int i = 0; i <paymentCount;i++)if (payments[i].getAssessment()==a)total=total.add(payments[i].getAmount());
        return total;
    }
    private static BigDecimal penaltiesForObligation(TaxObligation o) {
        BigDecimal total=BigDecimal.ZERO;
        for (int i = 0; i <penaltyCount;i++)if (penalties[i].getObligation()==o)total=total.add(penalties[i].getPenaltyAmount());
        return total;
    }
    private static BigDecimal balanceForAssessment(TaxAssessment a) {
        return a.calculateAssessmentTotal().add(penaltiesForObligation(a.getDeclaration().getObligation())).subtract(paidForAssessment(a));
    }
    private static BigDecimal allOutstandingBalances() {
        BigDecimal total=BigDecimal.ZERO;
        for (int i = 0; i <assessmentCount;i++)if ("CONFIRMED".equals(assessments[i].getStatus())) {
            BigDecimal b=balanceForAssessment(assessments[i]);
            if (b.compareTo(BigDecimal.ZERO)>0)total=total.add(b);
        }
        return total;
    }
    private static boolean hasOutstandingForTaxpayer(RegisteredTaxpayer t) {
        for (int i = 0; i <obligationCount;i++)if (obligations[i].getTaxpayer().getTin().equals(t.getTin())&&LocalDate.now().isAfter(obligations[i].getDueDate())) {
            for (int j = 0; j <assessmentCount;j++)if (assessments[j].getDeclaration().getObligation()==obligations[i]&&"CONFIRMED".equals(assessments[j].getStatus())&&balanceForAssessment(assessments[j]).compareTo(BigDecimal.ZERO)>0)return true;
        }
        return false;
    }
    private static boolean hasUnresolvedDeclaration(RegisteredTaxpayer t) {
        for (int i = 0; i <declarationCount;i++)if (declarations[i].getObligation().getTaxpayer().getTin().equals(t.getTin())&&!("APPROVED".equals(declarations[i].getStatus())||"REJECTED".equals(declarations[i].getStatus())))return true;
        return false;
    }
    private static void replaceAssessment(TaxAssessment old,TaxAssessment replacement) {
        for (int i = 0; i <assessmentCount;i++)if (assessments[i]==old)assessments[i]=replacement;
    }
    private static void replaceRefund(TaxRefund old,TaxRefund replacement) {
        for (int i = 0; i <refundCount;i++)if (refunds[i]==old)refunds[i]=replacement;
    }
    private static void replaceClearance(TaxClearance old,TaxClearance replacement) {
        for (int i = 0; i <clearanceCount;i++)if (clearances[i]==old)clearances[i]=replacement;
    }
    private static boolean matches(Identifiable x,String key) {
        return x.getId().equalsIgnoreCase(key)||x.getDisplayName().equalsIgnoreCase(key);
    }
    private static TaxType findTaxType(String id) {
        for (int i = 0; i <taxTypeCount;i++)if (taxTypes[i].getTaxTypeId().equalsIgnoreCase(id))return taxTypes[i];
        return null;
    }
    private static TaxObligation findObligation(String id) {
        for (int i = 0; i <obligationCount;i++)if (obligations[i].getObligationId().equalsIgnoreCase(id))return obligations[i];
        return null;
    }
    private static TaxDeclaration findDeclaration(String id) {
        for (int i = 0; i <declarationCount;i++)if (declarations[i].getDeclarationId().equalsIgnoreCase(id))return declarations[i];
        return null;
    }
    private static TaxAssessment findAssessment(String id) {
        for (int i = 0; i <assessmentCount;i++)if (assessments[i].getAssessmentId().equalsIgnoreCase(id))return assessments[i];
        return null;
    }
    private static TaxPayment findPayment(String id) {
        for (int i = 0; i <paymentCount;i++)if (payments[i].getPaymentId().equalsIgnoreCase(id))return payments[i];
        return null;
    }
    private static Penalty findPenalty(String id) {
        for (int i = 0; i <penaltyCount;i++)if (penalties[i].getPenaltyId().equalsIgnoreCase(id))return penalties[i];
        return null;
    }
    private static TaxRefund findRefund(String id) {
        for (int i = 0; i <refundCount;i++)if (refunds[i].getRefundId().equalsIgnoreCase(id))return refunds[i];
        return null;
    }
    private static TaxClearance findClearance(String id) {
        for (int i = 0; i <clearanceCount;i++)if (clearances[i].getClearanceId().equalsIgnoreCase(id))return clearances[i];
        return null;
    }
    private static int totalRecords() {
        return individualCount+companyCount+officerCount+taxTypeCount+obligationCount+declarationCount+assessmentCount+paymentCount+penaltyCount+refundCount+clearanceCount;
    }
    private static void printSummaries(String heading,Identifiable[] records,int count) {
        System.out.println("\n--- "+heading+" ---");
        for (int i = 0; i <count;i++)System.out.println(records[i].getDisplayName()+" | ID: "+records[i].getId());
    }
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(INPUT.nextLine().trim());
            }
            catch(NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }
    private static String readChoice(String message,String... choices) {
        while (true) {
            System.out.print(message);
            String value=INPUT.nextLine().trim().toUpperCase();
            for(String c:choices)if (c.equals(value))return value;
            System.out.println("Choose one of: "+String.join(", ",choices));
        }
    }
    private static BigDecimal readRate(String message) {
        while (true) {
            BigDecimal x=readMoney(message);
            if (x.compareTo(new BigDecimal("100"))<=0)return x;
            System.out.println("Rate cannot exceed 100.");
        }
    }
    private static BigDecimal readSignedMoney(String message) {
        while (true) {
            System.out.print(message);
            String value=INPUT.nextLine().trim();
            try {
                if (!isValidMoneyText(value, true)) {
                    System.out.println("Use a number with at most two decimal places.");
                    continue;
                }
                BigDecimal x=new BigDecimal(value);
                if (x.abs().compareTo(new BigDecimal("999999999999.99"))<=0)return x;
                System.out.println("Amount is too large.");
            }
            catch(NumberFormatException e) {
                System.out.println("Invalid amount.");
            }
        }
    }
}
