package _27283.q3;

import java.util.Scanner;

public class Employer extends Entity {
    private String employerName;
    private String employerTIN;
    private String contact;

    public boolean setEmployerName(String employerName) {
        if (employerName != null && !employerName.trim().isEmpty()) {
            this.employerName = employerName.trim();
            return true;
        }
        return false;
    }

    public boolean setEmployerTIN(String employerTIN) {
        if (employerTIN != null && employerTIN.matches("\\d{9}")) {
            this.employerTIN = employerTIN;
            return true;
        }
        return false;
    }

    public boolean setContact(String contact) {
        if (contact != null && contact.matches("\\d{10}")) {
            this.contact = contact;
            return true;
        }
        return false;
    }

    public void inputEmployerData(Scanner scanner) {
        System.out.println("=== Employer Registration ===");

        // Input employer name
        while (true) {
            System.out.print("Enter employer name: ");
            String name = scanner.nextLine();
            if (setEmployerName(name)) {
                break;
            }
            System.out.println("Invalid employer name! Name cannot be empty.");
        }

        // Input employer TIN
        while (true) {
            System.out.print("Enter employer TIN (9 digits): ");
            String taxId = scanner.nextLine();
            if (setEmployerTIN(taxId)) {
                break;
            }
            System.out.println("Invalid TIN! Must be exactly 9 digits.");
        }

        // Input contact
        while (true) {
            System.out.print("Enter contact phone (10 digits): ");
            String phone = scanner.nextLine();
            if (setContact(phone)) {
                break;
            }
            System.out.println("Invalid phone number! Must be exactly 10 digits.");
        }
    }

    public void displayEmployerInfo() {
        String output = String.format("Employer: %s, TIN: %s, Contact: %s",
                employerName, employerTIN, contact) + "_27283";
        System.out.println(output);
    }
}