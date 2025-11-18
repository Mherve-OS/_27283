package _27283.q6;

import java.util.Date;

public class Allowance extends Deduction {
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction);
        setOvertimeHours(overtimeHours);
        setOvertimeRate(overtimeRate);
        setBonus(bonus);
    }


    public double getOvertimeHours() {
        return overtimeHours;
    }
    public double getOvertimeRate() {
        return overtimeRate;
    }
    public double getBonus() {
        return bonus;
    }

    public void setOvertimeHours(double overtimeHours) {
        if (overtimeHours < 0) {
            System.out.println("Overtime hours cannot be negative.");
        }
        this.overtimeHours = overtimeHours;
    }
    public void setOvertimeRate(double overtimeRate) {
        if (overtimeRate < 0) {
            System.out.println("Overtime rate cannot be negative.");
        }
        this.overtimeRate = overtimeRate;
    }
    public void setBonus(double bonus) {
        if (bonus < 0) {
            System.out.println("Bonus cannot be negative.");
        }
        this.bonus = bonus;
    }
}
