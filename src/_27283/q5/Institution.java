package _27283.q5;

import java.util.Date;

public class Institution extends Entity {
    private String institutionName;
    private String code;
    private String address;

    public Institution(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        setInstitutionName(institutionName);
        setCode(code);
        setAddress(address);
    }


    public String getInstitutionName() {
        return institutionName;
    }
    public String getCode() {
        return code;
    }
    public String getAddress() {
        return address;
    }


    public void setInstitutionName(String institutionName) {
        if (institutionName == null || institutionName.trim().isEmpty()) {
            System.out.println("Institution name cannot be empty.");
        }
        this.institutionName = institutionName;
    }
    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            System.out.println("Institution code must be at least 3 characters.");
        }
        this.code = code;
    }
    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            System.out.println("Address cannot be empty.");
        }
        this.address = address;
    }
}
