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

import java.util.Scanner;

public class Main {

    // One shared Scanner for the entire application
    private static final Scanner INPUT = new Scanner(System.in);

    // Fixed-size arrays for storing records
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

    // Counters track how many records have actually been saved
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

    private static void handleOption(int option) {

        switch (option) {

            case 0:
                running = false;
                System.out.println("Thank you for using TAMS. Goodbye!");
                break;

            case 1:
            case 2:
            case 3:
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
}

