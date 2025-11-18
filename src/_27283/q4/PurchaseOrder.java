package _27283.q4;

import java.util.Date;

public class PurchaseOrder extends Product {
    private String poNumber;
    private Date orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode, String supplierName, String supplierTIN, String contact, String productName, double unitPrice, int quantity, String poNumber, Date orderDate, double totalAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity);
        setPoNumber(poNumber);
        setOrderDate(orderDate);
        setTotalAmount(totalAmount);
    }


    public String getPoNumber() {
        return poNumber;
    }
    public Date getOrderDate() {
        return orderDate;
    }
    public double getTotalAmount() {
        return totalAmount;
    }


    public void setPoNumber(String poNumber) {
        if (poNumber == null || poNumber.trim().isEmpty()) {
            System.out.println("Po Number cannot be empty.");
        }
        this.poNumber = poNumber;
    }
    public void setOrderDate(Date orderDate) {
        if (orderDate == null) {
            System.out.println("Order date cannot be null.");
        }
        this.orderDate = orderDate;
    }
    public void setTotalAmount(double totalAmount) {
        if (totalAmount <= 0) {
            System.out.println("Total amount must be greater than 0.");
        }
        this.totalAmount = totalAmount;
    }
}
