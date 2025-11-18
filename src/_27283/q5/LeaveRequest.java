package _27283.q5;

import java.util.Date;

public class LeaveRequest extends AttendanceRecord {
    private Date requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic, String sessionID, String status, Date requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic, sessionID, status);
        setRequestDate(requestDate);
        setReason(reason);
        setApproved(approved);
    }


    public Date getRequestDate() {
        return requestDate;
    }
    public String getReason() {
        return reason;
    }
    public boolean isApproved() {
        return approved;
    }


    public void setRequestDate(Date requestDate) {
        if (requestDate == null) {
            System.out.println("Request date cannot be null.");
        }
        this.requestDate = requestDate;
    }
    public void setReason(String reason) {
        if (reason == null || reason.trim().isEmpty()) {
            System.out.println("Reason for leave cannot be empty.");
        }
        this.reason = reason;
    }
    public void setApproved(boolean approved) {
        this.approved = approved;
    }
}
