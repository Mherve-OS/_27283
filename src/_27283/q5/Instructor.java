package _27283.q5;

import java.util.Date;

public class Instructor extends Course {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits);
        setInstructorName(instructorName);
        setEmail(email);
        setPhone(phone);
    }


    public String getInstructorName() {
        return instructorName;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }


    public void setInstructorName(String instructorName) {
        if (instructorName == null || instructorName.trim().isEmpty()) {
            System.out.println("Instructor name cannot be empty.");
        }
        this.instructorName = instructorName;
    }
    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format.");
        }
        this.email = email;
    }
    public void setPhone(String phone) {
        if (phone == null || !phone.matches("^\\d{10}$")) {
            System.out.println("Phone must be exactly 10 digits.");
        }
        this.phone = phone;
    }
}
