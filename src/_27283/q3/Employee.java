package _27283.q3;

import java.util.Scanner;

public class Employee extends Entity {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public boolean setEmployeeName(String employeeName) {
        if (employeeName != null && !employeeName.trim().isEmpty()) {
            this.employeeName = employeeName.trim();
            return true;
        }
        return false;
    }

    public boolean setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
            return true;
        }
        return false;
    }

    public boolean setEmployeeTIN(String employeeTIN) {
        if (employeeTIN != null && employeeTIN.matches("\\d{9}")) {
            this.employeeTIN = employeeTIN;
            return true;
        }
        return false;
    }

    public void inputEmployeeData(Scanner scanner) {
        System.out.println("=== Employee Registration ===");

        // Input employee name
        while (true) {
            System.out.print("Enter employee name: ");
            String name = scanner.nextLine();
            if (setEmployeeName(name)) {
                break;
            }
            System.out.println("Invalid employee name! Name cannot be empty.");
        }

        // Input salary
        while (true) {
            System.out.print("Enter salary (must be > 0): ");
            try {
                double sal = Double.parseDouble(scanner.nextLine());
                if (setSalary(sal)) {
                    break;
                }
                System.out.println("Invalid salary! Must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }

        // Input employee TIN
        while (true) {
            System.out.print("Enter employee TIN (9 digits): ");
            String taxId = scanner.nextLine();
            if (setEmployeeTIN(taxId)) {
                break;
            }
            System.out.println("Invalid TIN! Must be exactly 9 digits.");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void displayEmployeeInfo() {
        String output = String.format("Employee: %s, Salary: $%.2f, TIN: %s",
                employeeName, salary, employeeTIN) + "_27283";
        System.out.println(output);
    }
}