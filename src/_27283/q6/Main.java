package _27283.q6;

import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Date now = new Date();

        String orgName = "Rwanda Social Security Board";
        String orgCode = "RSSB";
        String rssbNum = "10002000";
        String orgEmail = "contact@rssb.rw";
        String deptName = "IT Department";
        String deptCode = "IT001";
        String managerName = "Jean Mugabo";

        System.out.println("\n ID:27283 - 6. PAYROLL MANAGEMENT SYSTEM");
        System.out.println("-------------------------------------------");
        System.out.println("Processing payroll for: " + deptName);
        System.out.println();


        System.out.print("Enter Employee Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter Employee Position: ");
        String position = scanner.nextLine();

        System.out.print("Enter Employee ID: ");
        int empID = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Base Salary: ");
        double baseSalary = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Transport Allowance: ");
        double transport = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Housing Allowance: ");
        double housing = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Overtime Hours: ");
        double otHours = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Overtime Rate: ");
        double otRate = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Bonus: ");
        double bonus = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter PAYE Tax amount: ");
        double payeTax = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Loan Deduction amount: ");
        double loan = Double.parseDouble(scanner.nextLine());

        System.out.println();


        // rssbContribution = 5% of basicPay
        double rssbContribution = baseSalary * 0.05;

        // grossSalary = basic + allowances
        double overtimePay = otHours * otRate;
        double grossSalary = baseSalary + transport + housing + overtimePay + bonus;

        // net = gross - deductions
        double totalDeductions = rssbContribution + payeTax + loan;
        double netSalary = grossSalary - totalDeductions;


        Payslip payslip = new Payslip(1, now, now, orgName, orgCode, rssbNum, orgEmail, deptName, deptCode, managerName, empID, fullName, position, baseSalary, true, 11, 2025, now, now, baseSalary, transport, housing, rssbContribution, payeTax, loan, otHours, otRate, bonus, grossSalary, totalDeductions, netSalary, "PS" + empID + "112025", now);


        String finalPayslip = payslip.generatePayslip();
        System.out.println(finalPayslip);

        scanner.close();
    }
}