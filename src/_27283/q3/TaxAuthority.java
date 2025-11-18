package _27283.q3;

import java.util.Scanner;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public boolean setAuthorityName(String authorityName) {
        if (authorityName != null && !authorityName.trim().isEmpty() && containsOnlyLettersAndSpaces(authorityName)) {
            this.authorityName = authorityName.trim();
            return true;
        }
        return false;
    }

    public boolean setRegion(String region) {
        if (region != null && !region.trim().isEmpty() && containsOnlyLettersAndSpaces(region)) {
            this.region = region.trim();
            return true;
        }
        return false;
    }

    public boolean setEmail(String email) {
        if (isValidEmail(email)) {
            this.email = email.trim();
            return true;
        }
        return false;
    }

    private boolean containsOnlyLettersAndSpaces(String text) {
        return text.matches("[a-zA-Z\\s]+");
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) return false;
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    public void inputTaxAuthorityData(Scanner scanner) {
        System.out.println("=== Tax Authority Registration ===");

        // Input authority name
        while (true) {
            System.out.print("Enter authority name (letters only): ");
            String name = scanner.nextLine();
            if (setAuthorityName(name)) {
                break;
            }
            System.out.println("Invalid authority name! Please use only letters and spaces.");
        }

        // Input region
        while (true) {
            System.out.print("Enter region (letters only): ");
            String reg = scanner.nextLine();
            if (setRegion(reg)) {
                break;
            }
            System.out.println("Invalid region! Please use only letters and spaces.");
        }

        // Input email
        while (true) {
            System.out.print("Enter email: ");
            String em = scanner.nextLine();
            if (setEmail(em)) {
                break;
            }
            System.out.println("Invalid email format! Please enter a valid email.");
        }
    }

    public void displayAuthorityInfo() {
        String output = String.format("Authority: %s, Region: %s, Email: %s",
                authorityName, region, email) + "_27283";
        System.out.println(output);
    }
}