package _27283.q3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TaxAssessment extends Entity {
    private String assessmentDate;
    private double assessedTax;

    public boolean setAssessmentDate(String assessmentDate) {
        if (assessmentDate != null && !assessmentDate.trim().isEmpty()) {
            this.assessmentDate = assessmentDate.trim();
            return true;
        }
        return false;
    }

    public boolean setAssessedTax(double assessedTax) {
        if (assessedTax >= 0) {
            this.assessedTax = assessedTax;
            return true;
        }
        return false;
    }

    public void inputTaxAssessmentData(Scanner scanner) {
        System.out.println("=== Tax Assessment ===");

        // Set current date as assessment date
        this.assessmentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        // Input assessed tax
        while (true) {
            System.out.print("Enter assessed tax amount (must be >= 0): ");
            try {
                double tax = Double.parseDouble(scanner.nextLine());
                if (setAssessedTax(tax)) {
                    break;
                }
                System.out.println("Invalid tax amount! Must be greater than or equal to 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    public double getAssessedTax() {
        return assessedTax;
    }

    public void displayAssessmentInfo() {
        String output = String.format("Assessment Date: %s, Assessed Tax: $%.2f",
                assessmentDate, assessedTax) + "_27283";
        System.out.println(output);
    }
}