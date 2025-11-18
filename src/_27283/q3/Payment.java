package _27283.q3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Payment extends Entity {
    private String paymentDate;
    private double paymentAmount;

    public boolean setPaymentDate(String paymentDate) {
        if (paymentDate != null && !paymentDate.trim().isEmpty()) {
            this.paymentDate = paymentDate.trim();
            return true;
        }
        return false;
    }

    public boolean setPaymentAmount(double paymentAmount) {
        if (paymentAmount > 0) {
            this.paymentAmount = paymentAmount;
            return true;
        }
        return false;
    }

    public void inputPaymentData(Scanner scanner) {
        System.out.println("=== Payment Processing ===");

        // Set current date as payment date
        this.paymentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        // Input payment amount
        while (true) {
            System.out.print("Enter payment amount (must be > 0): ");
            try {
                double amount = Double.parseDouble(scanner.nextLine());
                if (setPaymentAmount(amount)) {
                    break;
                }
                System.out.println("Invalid payment amount! Must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    public void displayPaymentInfo() {
        String output = String.format("Payment Date: %s, Amount: $%.2f",
                paymentDate, paymentAmount) + "_27283";
        System.out.println(output);
    }
}