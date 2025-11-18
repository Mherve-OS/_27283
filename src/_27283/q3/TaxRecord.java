package _27283.q3;

import java.util.Scanner;

public final class TaxRecord extends Entity {
    private String receiptNo;
    private double totalTax;
    private double credits;

    public boolean setReceiptNo(String receiptNo) {
        if (receiptNo != null && !receiptNo.trim().isEmpty()) {
            this.receiptNo = receiptNo.trim();
            return true;
        }
        return false;
    }

    public boolean setCredits(double credits) {
        if (credits >= 0) {
            this.credits = credits;
            return true;
        }
        return false;
    }

    public void inputTaxRecordData(Scanner scanner) {
        System.out.println("=== Tax Record Creation ===");

        // Input receipt number
        while (true) {
            System.out.print("Enter receipt number: ");
            String receipt = scanner.nextLine();
            if (setReceiptNo(receipt)) {
                break;
            }
            System.out.println("Invalid receipt number! Cannot be empty.");
        }

        // Input credits
        while (true) {
            System.out.print("Enter tax credits (must be >= 0): ");
            try {
                double cred = Double.parseDouble(scanner.nextLine());
                if (setCredits(cred)) {
                    break;
                }
                System.out.println("Invalid credits! Must be greater than or equal to 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    public double computeTax(double salary, double rate, double credits) {
        this.totalTax = (salary * rate) - credits;
        if (this.totalTax < 0) {
            this.totalTax = 0;
        }
        return this.totalTax;
    }

    public void displayTaxRecord() {
        String output = String.format("Receipt: %s, Total Tax: $%.2f, Credits: $%.2f",
                receiptNo, totalTax, credits) + "_27283";
        System.out.println(output);
    }

    public double getTotalTax() {
        return totalTax;
    }

    public double getCredits() {
        return credits;
    }
}