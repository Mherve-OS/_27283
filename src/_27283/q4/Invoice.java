package _27283.q4;

import java.util.Date;

public class Invoice extends Inspection {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode, String supplierName, String supplierTIN, String contact, String productName, double unitPrice, int quantity, String poNumber, Date orderDate, double totalAmount, Date deliveryDate, String deliveredBy, String inspectorName, String status, String remarks, String invoiceNo, double invoiceAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount, deliveryDate, deliveredBy, inspectorName, status, remarks);
        setInvoiceNo(invoiceNo);
        setInvoiceAmount(invoiceAmount);
    }


    public String getInvoiceNo() {
        return invoiceNo;
    }
    public double getInvoiceAmount() {
        return invoiceAmount;
    }


    public void setInvoiceNo(String invoiceNo) {
        if (invoiceNo == null || invoiceNo.trim().isEmpty()) {
            System.out.println("Invoice number cannot be empty.");
        }
        this.invoiceNo = invoiceNo;
    }
    public void setInvoiceAmount(double invoiceAmount) {
        if (invoiceAmount <= 0) {
            System.out.println("Invoice amount must be greater than 0.");
        }
        this.invoiceAmount = invoiceAmount;
    }
}