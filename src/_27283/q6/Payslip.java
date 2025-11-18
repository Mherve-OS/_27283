package _27283.q6;

import java.util.Date;

public final class Payslip extends Payroll { // 'final' as requested
    private String payslipNumber;
    private Date issueDate;

    public Payslip(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered, int month, int year, Date startDate, Date endDate, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus, double grossSalary, double totalDeductions, double netSalary, String payslipNumber, Date issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus, grossSalary, totalDeductions, netSalary);
        setPayslipNumber(payslipNumber);
        setIssueDate(issueDate);
    }


    public String getPayslipNumber() {
        return payslipNumber;
    }
    public Date getIssueDate() {
        return issueDate;
    }

    public void setPayslipNumber(String payslipNumber) {
        if (payslipNumber == null || payslipNumber.trim().isEmpty()) {
            System.out.println("Payslip number cannot be empty.");
        }
        this.payslipNumber = payslipNumber;
    }
    public void setIssueDate(Date issueDate) {
        if (issueDate == null) {
            System.out.println("Issue date cannot be null.");
        }
        this.issueDate = issueDate;
    }


    public String generatePayslip() {
        String f = "%,.2f";


        double overtimePay = getOvertimeHours() * getOvertimeRate();

        return "====================================================\n" +
                "                     PAYSLIP                      \n" +
                "====================================================\n" +
                " Organization: " + getOrgName() + " (RSSB: " + getRssbNumber() + ")\n" +
                " Payslip No: " + getPayslipNumber() + "\n" +
                " Issue Date: " + getIssueDate() + "\n" +
                " Pay Period: " + getMonth() + "/" + getYear() + "\n" +
                "----------------------------------------------------\n" +
                " Employee: " + getFullName() + " (ID: " + getEmployeeID() + ")\n" +
                " Department: " + getDeptName() + "\n" +
                " Position: " + getPosition() + "\n" +
                "----------------------------------------------------\n" +
                " EARNINGS & ALLOWANCES    AMOUNT (RWF) \n" +
                "----------------------------------------------------\n" +
                " Basic Pay: " + String.format(f, getBasicPay()) + "\n" +
                " Transport Allowance: " + String.format(f, getTransportAllowance()) + "\n" +
                " Housing Allowance: " + String.format(f, getHousingAllowance()) + "\n" +
                " Overtime (" + getOvertimeHours() + " hrs): " + String.format(f, overtimePay) + "\n" +
                " Bonus: " + String.format(f, getBonus()) + "\n" +
                "\n" +
                " GROSS SALARY: " + String.format(f, getGrossSalary()) + "\n" +
                "----------------------------------------------------\n" +
                " DEDUCTIONS               AMOUNT (RWF) \n" +
                "----------------------------------------------------\n" +
                " RSSB Contribution (5%): " + String.format(f, getRssbContribution()) + "\n" +
                " PAYE Tax: " + String.format(f, getPayeTax()) + "\n" +
                " Loan Deduction: " + String.format(f, getLoanDeduction()) + "\n" +"\n" +
                " TOTAL DEDUCTIONS: " + String.format(f, getTotalDeductions()) + "\n" + "\n" +
                " *NET SALARY (Take Home): " + String.format(f, getNetSalary());
    }
}
