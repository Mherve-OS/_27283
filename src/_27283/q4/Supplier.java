package _27283.q4;

import java.util.Date;

public class Supplier extends Department {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode, String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode);
        setSupplierName(supplierName);
        setSupplierTIN(supplierTIN);
        setContact(contact);
    }


    public String getSupplierName() {
        return supplierName;
    }
    public String getSupplierTIN() {
        return supplierTIN;
    }
    public String getContact() {
        return contact;
    }


    public void setSupplierName(String supplierName) {
        if (supplierName == null || supplierName.trim().isEmpty()) {
            System.out.println("Supplier name cannot be empty.");
        }
        this.supplierName = supplierName;
    }
    public void setSupplierTIN(String supplierTIN) {
        if (supplierTIN == null || !supplierTIN.matches("^\\d{9}$")) {
            System.out.println("Supplier TIN must be exactly 9 digits.");
        }
        this.supplierTIN = supplierTIN;
    }
    public void setContact(String contact) {
        if (contact == null || !contact.matches("^\\d{10}$")) {
            System.out.println("Contact phone must be exactly 10 digits.");
        }
        this.contact = contact;
    }
}
