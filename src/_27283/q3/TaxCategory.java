package _27283.q3;

import java.util.Scanner;

public class TaxCategory extends Entity {
    private String categoryName;
    private double rate;
    private String code;

    public boolean setCategoryName(String categoryName) {
        if (categoryName != null && !categoryName.trim().isEmpty() && containsOnlyLettersAndSpaces(categoryName)) {
            this.categoryName = categoryName.trim();
            return true;
        }
        return false;
    }

    public boolean setRate(double rate) {
        if (rate > 0) {
            this.rate = rate;
            return true;
        }
        return false;
    }

    public boolean setCode(String code) {
        if (code != null && code.length() >= 3) {
            this.code = code;
            return true;
        }
        return false;
    }

    private boolean containsOnlyLettersAndSpaces(String text) {
        return text.matches("[a-zA-Z\\s]+");
    }

    public void inputTaxCategoryData(Scanner scanner) {
        System.out.println("=== Tax Category Setup ===");

        // Input category name
        while (true) {
            System.out.print("Enter category name (letters only): ");
            String name = scanner.nextLine();
            if (setCategoryName(name)) {
                break;
            }
            System.out.println("Invalid category name! Please use only letters and spaces.");
        }

        // Input rate
        while (true) {
            System.out.print("Enter tax rate (must be > 0): ");
            try {
                double taxRate = Double.parseDouble(scanner.nextLine());
                if (setRate(taxRate)) {
                    break;
                }
                System.out.println("Invalid tax rate! Must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }

        // Input code
        while (true) {
            System.out.print("Enter category code (min 3 characters): ");
            String cd = scanner.nextLine();
            if (setCode(cd)) {
                break;
            }
            System.out.println("Invalid code! Must be at least 3 characters long.");
        }
    }

    public double getRate() {
        return rate;
    }

    public void displayCategoryInfo() {
        String output = String.format("Category: %s, Rate: %.2f%%, Code: %s",
                categoryName, rate * 100, code) + "_27283";
        System.out.println(output);
    }
}