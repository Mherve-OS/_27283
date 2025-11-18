package _27283.q6;

import java.util.Date;

public class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName) {super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        setDeptName(deptName);
        setDeptCode(deptCode);
        setManagerName(managerName);
    }


    public String getDeptName() {
        return deptName;
    }
    public String getDeptCode() {
        return deptCode;
    }
    public String getManagerName() {
        return managerName;
    }

    public void setDeptName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) {
            System.out.println("Department name cannot be empty.");
        }
        this.deptName = deptName;
    }
    public void setDeptCode(String deptCode) {
        if (deptCode == null || deptCode.length() < 3) {
            System.out.println("Department code must be at least 3 characters.");
        }
        this.deptCode = deptCode;
    }
    public void setManagerName(String managerName) {
        if (managerName == null || managerName.trim().isEmpty()) {
            System.out.println("Manager name cannot be empty.");
        }
        this.managerName = managerName;
    }
}