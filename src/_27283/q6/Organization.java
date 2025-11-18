package _27283.q6;

import java.util.Date;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, Date createdDate, Date updatedDate, String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        setOrgName(orgName);
        setOrgCode(orgCode);
        setRssbNumber(rssbNumber);
        setContactEmail(contactEmail);
    }


    public String getOrgName() {
        return orgName;
    }
    public String getOrgCode() {
        return orgCode;
    }
    public String getRssbNumber() {
        return rssbNumber;
    }
    public String getContactEmail() {
        return contactEmail;
    }

    public void setOrgName(String orgName) {
        if (orgName == null || orgName.trim().isEmpty()) {
            System.out.println("Organization name cannot be empty.");
        }
        this.orgName = orgName;
    }
    public void setOrgCode(String orgCode) {
        if (orgCode == null || orgCode.length() < 3) {
            System.out.println("Organization code must be at least 3 characters.");
        }
        this.orgCode = orgCode;
    }
    public void setRssbNumber(String rssbNumber) {
        if (rssbNumber == null || !rssbNumber.matches("^\\d{8}$")) {
            System.out.println("RSSB Number must be exactly 8 digits.");
        }
        this.rssbNumber = rssbNumber;
    }
    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format.");
        }
        this.contactEmail = contactEmail;
    }
}
