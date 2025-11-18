package _27283.q5;

import java.util.Date;

public class Course extends Department {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead);
        setCourseName(courseName);
        setCourseCode(courseCode);
        setCredits(credits);
    }


    public String getCourseName() {
        return courseName;
    }
    public String getCourseCode() {
        return courseCode;
    }
    public int getCredits() {
        return credits;
    }


    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            System.out.println("Course name cannot be empty.");
        }
        this.courseName = courseName;
    }
    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            System.out.println("Course code cannot be empty.");
        }
        this.courseCode = courseCode;
    }
    public void setCredits(int credits) {
        if (credits <= 0) {
            System.out.println("Credits must be greater than 0.");
        }
        this.credits = credits;
    }
}
