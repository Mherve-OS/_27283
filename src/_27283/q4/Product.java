package _27283.q4;

import java.util.Date;

public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode, String supplierName, String supplierTIN, String contact, String productName, double unitPrice, int quantity) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact);
        setProductName(productName);
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }


    public String getProductName() {
        return productName;
    }
    public double getUnitPrice() {
        return unitPrice;
    }
    public int getQuantity() {
        return quantity;
    }


    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            System.out.println("Product name cannot be empty.");
        }
        this.productName = productName;
    }
    public void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0) {
            System.out.println("Unit price must be greater than 0.");
        }
        this.unitPrice = unitPrice;
    }
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }
}
