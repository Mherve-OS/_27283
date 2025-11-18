package _27283.q6;

import java.util.Date;

public class SalaryStructure extends PayrollPeriod {
    private double basicPay; // This is the same as baseSalary
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay, double transportAllowance, double housingAllowance) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate);
        setBasicPay(basicPay);
        setTransportAllowance(transportAllowance);
        setHousingAllowance(housingAllowance);
    }


    public double getBasicPay() {
        return basicPay;
    }
    public double getTransportAllowance() {
        return transportAllowance;
    }
    public double getHousingAllowance() {
        return housingAllowance;
    }

    public void setBasicPay(double basicPay) {
        if (basicPay < 0) {
            System.out.println("Basic pay cannot be negative.");
        }
        this.basicPay = basicPay;
    }
    public void setTransportAllowance(double transportAllowance) {
        if (transportAllowance < 0) {
            System.out.println("Transport allowance cannot be negative.");
        }
        this.transportAllowance = transportAllowance;
    }
    public void setHousingAllowance(double housingAllowance) {
        if (housingAllowance < 0) {
            System.out.println("Housing allowance cannot be negative.");
        }
        this.housingAllowance = housingAllowance;
    }
}
