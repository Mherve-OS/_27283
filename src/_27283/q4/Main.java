package _27283.q4;

import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Date now = new Date();

        String orgName = "Global Corp";
        String orgAddress = "1 Tech Park";
        String orgEmail = "admin@globalcorp.com";
        String deptName = "Procurement";
        String deptCode = "PROC1";


        System.out.println("\n ID:27283 - 4. PROCUREMENT MANAGEMENT SYSTEM ");

        System.out.print("Enter Supplier Name: ");
        String supplierName = scanner.nextLine();

        System.out.print("Enter Supplier TIN (9 digits): ");
        String supplierTIN = scanner.nextLine();

        System.out.print("Enter Supplier Phone (10 digits): ");
        String supplierPhone = scanner.nextLine();

        System.out.println("\n--- Register New Product ---");
        System.out.print("Enter Product Name: ");
        String productName = scanner.nextLine();

        System.out.print("Enter Unit Price (e.g., 150.75): ");
        double unitPrice = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Quantity (e.g., 50): ");
        int quantity = Integer.parseInt(scanner.nextLine());

        double poTotalAmount = unitPrice * quantity;
        System.out.println("PO Total: " + String.format("%.2f", poTotalAmount) + " Rwf");
        System.out.println();



        String poNumber = "PO-1005";
        String deliveredBy = "herve";
        String inspectorName = "muyoboke";
        String inspectionStatus = "Passed";
        String remarks = "All items match PO.";
        String invoiceNo = "INV-1";


        double invoiceAmount = poTotalAmount;
        String summary = "procurement cycle for IT assets completed.";


        ProcurementReport report = new ProcurementReport(1, now, now, orgName, orgAddress, orgEmail, deptName, deptCode, supplierName, supplierTIN, supplierPhone, productName, unitPrice, quantity, poNumber, now, poTotalAmount, now, deliveredBy, inspectorName, inspectionStatus, remarks, invoiceNo, invoiceAmount, now, summary);


        double finalTotal = report.calculateTotal();

        System.out.println(report.toString());
        System.out.println("Total from calculateTotal(): " + String.format("%.2f", finalTotal) + " Rwf");

        scanner.close();
    }
}
