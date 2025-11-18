package _27283.q4;

import java.util.Date;

public class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail, String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        setDeptName(deptName);
        setDeptCode(deptCode);
    }


    public String getDeptName() {
        return deptName;
    }
    public String getDeptCode() {
        return deptCode;
    }


    public void setDeptName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) {
            System.out.println("Department name cannot be empty.");
        }
        this.deptName = deptName;
    }
    public void setDeptCode(String deptCode) {
        if (deptCode == null || !deptCode.matches("^[a-zA-Z0-9]{3,}$")) {
            System.out.println("Department code must be alphanumeric and at least 3 characters long.");
        }
        this.deptCode = deptCode;
    }
}
