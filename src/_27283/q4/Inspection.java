package _27283.q4;

import java.util.Date;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status;
    private String remarks;

    //constructor
    public Inspection(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode, String supplierName, String supplierTIN, String contact, String productName, double unitPrice, int quantity, String poNumber, Date orderDate, double totalAmount, Date deliveryDate, String deliveredBy, String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, totalAmount, deliveryDate, deliveredBy);setInspectorName(inspectorName);
        setStatus(status);
        setRemarks(remarks);
    }


    // Getters and setters
    public String getInspectorName() {
        return inspectorName;
    }
    public String getStatus() {
        return status;
    }
    public String getRemarks() {
        return remarks;
    }


    public void setInspectorName(String inspectorName) {
        if (inspectorName == null || inspectorName.trim().isEmpty()) {
            System.out.println("Inspector name cannot be empty.");
        }
        this.inspectorName = inspectorName;
    }
    public void setStatus(String status) {
        if (status == null || (!status.equalsIgnoreCase("Passed") && !status.equalsIgnoreCase("Failed"))) {
            System.out.println("Status must be 'Passed' or 'Failed'.");
        }
        this.status = status;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
