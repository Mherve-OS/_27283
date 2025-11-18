package _27283.q3;

import java.util.Scanner;

public class TaxDeclaration extends Entity {
    private String declarationMonth;
    private double totalIncome;

    public boolean setDeclarationMonth(String declarationMonth) {
        if (declarationMonth != null && !declarationMonth.trim().isEmpty()) {
            this.declarationMonth = declarationMonth.trim();
            return true;
        }
        return false;
    }

    public boolean setTotalIncome(double totalIncome) {
        if (totalIncome >= 0) {
            this.totalIncome = totalIncome;
            return true;
        }
        return false;
    }

    public void inputTaxDeclarationData(Scanner scanner) {
        System.out.println("=== Tax Declaration ===");

        // Input declaration month
        while (true) {
            System.out.print("Enter declaration month: ");
            String month = scanner.nextLine();
            if (setDeclarationMonth(month)) {
                break;
            }
            System.out.println("Invalid month! Month cannot be empty.");
        }

        // Input total income
        while (true) {
            System.out.print("Enter total income (must be >= 0): ");
            try {
                double income = Double.parseDouble(scanner.nextLine());
                if (setTotalIncome(income)) {
                    break;
                }
                System.out.println("Invalid income! Must be greater than or equal to 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public void displayDeclarationInfo() {
        String output = String.format("Month: %s, Total Income: $%.2f",
                declarationMonth, totalIncome) + "_27283";
        System.out.println(output);
    }
}