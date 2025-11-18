package _27283.q4;

import java.util.Date;

public final class ProcurementReport extends Invoice {
    private Date reportDate;
    private String summary;

    public ProcurementReport(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode, String supplierName, String supplierTIN, String contact, String productName, double unitPrice, int quantity, String poNumber, Date orderDate, double totalAmount, Date deliveryDate, String deliveredBy, String inspectorName, String status, String remarks, String invoiceNo, double invoiceAmount, Date reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount, deliveryDate, deliveredBy, inspectorName, status, remarks, invoiceNo, invoiceAmount);
        setReportDate(reportDate);
        setSummary(summary);
    }


    public Date getReportDate() {
        return reportDate;
    }
    public String getSummary() {
        return summary;
    }


    public void setReportDate(Date reportDate) {
        if (reportDate == null) {
            System.out.println("Report date cannot be null.");
        }
        this.reportDate = reportDate;
    }
    public void setSummary(String summary) {
        if (summary == null || summary.trim().isEmpty()) {
            System.out.println("Summary cannot be empty.");
        }
        this.summary = summary;
    }


    public double calculateTotal() {
        return getInvoiceAmount();
    }


    @Override
    public String toString() {
        return "--- PROCUREMENT REPORT (" + getReportDate() + ") ---\n" +
                " Organization: " + getOrgName() + "\n" +
                " Department: " + getDeptName() + "\n" +
                " Supplier: " + getSupplierName() + " (TIN: " + getSupplierTIN() + ")\n" +
                "\n--- ORDER DETAILS ---\n" +
                " Product: " + getProductName() + "\n" +
                " PO Number: " + getPoNumber() + "\n" +
                " PO Amount: " + String.format("%.2f", getTotalAmount()) + " Rwf \n" +
                "\n--- FINAL INVOICE & INSPECTION ---\n" +
                " Invoice No: " + getInvoiceNo() + "\n" +
                " Invoice Amt: " + String.format("%.2f", getInvoiceAmount()) + " Rwf \n" +
                " Inspection: " + getStatus() + " by " + getInspectorName() + "\n" +
                "\n--- SUMMARY --- \n " + getSummary() + "\n";
    }
}
