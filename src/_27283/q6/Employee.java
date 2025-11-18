package _27283.q6;

import java.util.Date;

public class Employee extends Department {
    private int employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;


    public Employee(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName);
        setEmployeeID(employeeID);
        setFullName(fullName);
        setPosition(position);
        setBaseSalary(baseSalary);
        setRssbRegistered(rssbRegistered);
    }


    public int getEmployeeID() {
        return employeeID;
    }
    public String getFullName() {
        return fullName;
    }
    public String getPosition() {
        return position;
    }
    public double getBaseSalary() {
        return baseSalary;
    }
    public boolean isRssbRegistered() {
        return rssbRegistered;
    }

    public void setEmployeeID(int employeeID) {
        if (employeeID < 1000) {
            System.out.println("Employee ID must be 1000 or greater.");
        }
        this.employeeID = employeeID;
    }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Employee full name cannot be empty.");
        }
        this.fullName = fullName;
    }
    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            System.out.println("Position cannot be empty.");
        }
        this.position = position;
    }
    public void setBaseSalary(double baseSalary) {
        if (baseSalary <= 0) {
            System.out.println("Base salary must be greater than 0.");
        }
        this.baseSalary = baseSalary;
    }
    public void setRssbRegistered(boolean rssbRegistered) {
        this.rssbRegistered = rssbRegistered;
    }
}
