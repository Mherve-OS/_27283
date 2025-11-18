package _27283.q3;

import java.util.Scanner;

public class Taxpayer extends Entity {
    private String tin;
    private String taxpayerName;
    private String address;

    public boolean setTin(String tin) {
        if (tin != null && tin.matches("\\d{9}")) {
            this.tin = tin;
            return true;
        }
        return false;
    }

    public boolean setTaxpayerName(String taxpayerName) {
        if (taxpayerName != null && !taxpayerName.trim().isEmpty()) {
            this.taxpayerName = taxpayerName.trim();
            return true;
        }
        return false;
    }

    public boolean setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address.trim();
            return true;
        }
        return false;
    }

    public void inputTaxpayerData(Scanner scanner) {
        System.out.println("=== Taxpayer Registration ===");

        // Input TIN
        while (true) {
            System.out.print("Enter TIN (9 digits): ");
            String taxId = scanner.nextLine();
            if (setTin(taxId)) {
                break;
            }
            System.out.println("Invalid TIN! Must be exactly 9 digits.");
        }

        // Input taxpayer name
        while (true) {
            System.out.print("Enter taxpayer name: ");
            String name = scanner.nextLine();
            if (setTaxpayerName(name)) {
                break;
            }
            System.out.println("Invalid name! Name cannot be empty.");
        }

        // Input address
        while (true) {
            System.out.print("Enter address: ");
            String addr = scanner.nextLine();
            if (setAddress(addr)) {
                break;
            }
            System.out.println("Invalid address! Address cannot be empty.");
        }
    }

    public void displayTaxpayerInfo() {
        String output = String.format("TIN: %s, Name: %s, Address: %s",
                tin, taxpayerName, address) + "_27283";
        System.out.println(output);
    }
}
