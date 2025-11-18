package _27283.q6;

import java.util.Date;

public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);
        setRssbContribution(rssbContribution);
        setPayeTax(payeTax);
        setLoanDeduction(loanDeduction);
    }


    public double getRssbContribution() {
        return rssbContribution;
    }
    public double getPayeTax() {
        return payeTax;
    }
    public double getLoanDeduction() {
        return loanDeduction;
    }


    public void setRssbContribution(double rssbContribution) {
        if (rssbContribution < 0) {
            System.out.println("RSSB contribution cannot be negative.");
        }
        this.rssbContribution = rssbContribution;
    }
    public void setPayeTax(double payeTax) {
        if (payeTax < 0) {
            System.out.println("PAYE tax cannot be negative.");
        }
        this.payeTax = payeTax;
    }
    public void setLoanDeduction(double loanDeduction) {
        if (loanDeduction < 0) {
            System.out.println("Loan deduction cannot be negative.");
        }
        this.loanDeduction = loanDeduction;
    }
}
