package _27283.q5;

import java.util.Date;

public class AttendanceRecord extends ClassSession {
    private String sessionID;
    private String status;

    public AttendanceRecord(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic, String sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic);
        setSessionID(sessionID);
        setStatus(status);
    }


    public String getSessionID() {
        return sessionID;
    }
    public String getStatus() {
        return status;
    }


    public void setSessionID(String sessionID) {
        if (sessionID == null || sessionID.trim().isEmpty()) {
            System.out.println("Session ID cannot be empty.");
        }
        this.sessionID = sessionID;
    }
    public void setStatus(String status) {
        if (status == null || (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent"))) {
            System.out.println("Status must be 'Present' or 'Absent'.");
        }
        this.status = status;
    }
}
