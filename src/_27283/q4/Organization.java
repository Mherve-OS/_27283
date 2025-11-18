package _27283.q4;

import java.util.Date;

public class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, Date createdDate, Date updatedDate, String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        setOrgName(orgName);
        setAddress(address);
        setContactEmail(contactEmail);
    }


    public String getOrgName() {
        return orgName;
    }
    public String getAddress() {
        return address;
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
    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            System.out.println("Address cannot be empty.");
        }
        this.address = address;
    }
    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format.");
        }
        this.contactEmail = contactEmail;
    }
}
