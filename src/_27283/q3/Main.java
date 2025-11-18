package _27283.q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Tax Administration System ===_27283");
        System.out.println();

        // Create Tax Authority
        TaxAuthority authority = new TaxAuthority();
        authority.inputTaxAuthorityData(scanner);
        System.out.println();

        // Create Tax Category
        TaxCategory category = new TaxCategory();
        category.inputTaxCategoryData(scanner);
        System.out.println();

        // Create Taxpayer
        Taxpayer taxpayer = new Taxpayer();
        taxpayer.inputTaxpayerData(scanner);
        System.out.println();

        // Create Employer
        Employer employer = new Employer();
        employer.inputEmployerData(scanner);
        System.out.println();

        // Create Employee
        Employee employee = new Employee();
        employee.inputEmployeeData(scanner);
        System.out.println();

        // Create Tax Declaration
        TaxDeclaration declaration = new TaxDeclaration();
        declaration.inputTaxDeclarationData(scanner);
        System.out.println();

        // Create Tax Assessment
        TaxAssessment assessment = new TaxAssessment();
        assessment.inputTaxAssessmentData(scanner);
        System.out.println();

        // Create Payment
        Payment payment = new Payment();
        payment.inputPaymentData(scanner);
        System.out.println();

        // Create Tax Record and Compute Tax
        TaxRecord taxRecord = new TaxRecord();
        taxRecord.inputTaxRecordData(scanner);

        // Compute tax using the formula: (salary × rate) – credits
        double computedTax = taxRecord.computeTax(
                employee.getSalary(),
                category.getRate(),
                taxRecord.getCredits()
        );

        System.out.println();
        System.out.println("=== SYSTEM SUMMARY ===_27283");
        System.out.println();

        // Display all information
        authority.displayAuthorityInfo();
        category.displayCategoryInfo();
        taxpayer.displayTaxpayerInfo();
        employer.displayEmployerInfo();
        employee.displayEmployeeInfo();
        declaration.displayDeclarationInfo();
        assessment.displayAssessmentInfo();
        payment.displayPaymentInfo();
        taxRecord.displayTaxRecord();

        System.out.println();
        System.out.printf("Computed Tax: $%.2f_27283%n", computedTax);
        System.out.println();
        System.out.println("=== END OF SYSTEM ===_27283");

        scanner.close();
    }
}