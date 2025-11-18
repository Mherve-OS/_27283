package _27283.q5;

import java.util.Date;

public class Student extends Instructor {
    private String studentName;
    private String studentID;
    private int age;

    public Student(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone);
        setStudentName(studentName);
        setStudentID(studentID);
        setAge(age);
    }


    public String getStudentName() {
        return studentName;
    }
    public String getStudentID() {
        return studentID;
    }
    public int getAge() {
        return age;
    }


    public void setStudentName(String studentName) {
        if (studentName == null || studentName.trim().isEmpty()) {
            System.out.println("Student name cannot be empty.");
        }
        this.studentName = studentName;
    }
    public void setStudentID(String studentID) {
        if (studentID == null || studentID.trim().isEmpty()) {
            System.out.println("Student ID cannot be empty.");
        }
        this.studentID = studentID;
    }
    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Age must be greater than 0.");
        }
        this.age = age;
    }
}
