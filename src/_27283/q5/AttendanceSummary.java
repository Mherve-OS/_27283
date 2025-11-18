package _27283.q5;

import java.util.Date;

public final class AttendanceSummary extends LeaveRequest { // 'final' as requested
    private Date reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic, String sessionID, String status, Date requestDate, String reason, boolean approved, Date reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic, sessionID, status, requestDate, reason, approved);
        setReportDate(reportDate);
        setTotalPresent(totalPresent);
        setTotalAbsent(totalAbsent);
    }


    public Date getReportDate() {
        return reportDate;
    }
    public int getTotalPresent() {
        return totalPresent;
    }
    public int getTotalAbsent() {
        return totalAbsent;
    }


    public void setReportDate(Date reportDate) {
        if (reportDate == null) {
            System.out.println("Report date cannot be null.");
        }
        this.reportDate = reportDate;
    }
    public void setTotalPresent(int totalPresent) {
        if (totalPresent < 0) {
            System.out.println("Total present cannot be negative.");
        }
        this.totalPresent = totalPresent;
    }
    public void setTotalAbsent(int totalAbsent) {
        if (totalAbsent < 0) {
            System.out.println("Total absent cannot be negative.");
        }
        this.totalAbsent = totalAbsent;
    }


    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        if (totalSessions == 0) {
            return 0.0;
        }
        return ((double) totalPresent / totalSessions) * 100.0;
    }


    @Override
    public String toString() {
        return "--- ATTENDANCE SUMMARY (" + getReportDate() + ") ---\n" +
                " Student: " + getStudentName() + " (ID: " + getStudentID() + ")\n" +
                " Course: " + getCourseName() + " (" + getCourseCode() + ")\n" +
                " Instructor: " + getInstructorName() + "\n" +
                "\n--- STATISTICS ---\n" +
                " Total Present: " + getTotalPresent() + "\n" +
                " Total Absent: " + getTotalAbsent() + "\n" +
                " Total Sessions: " + (getTotalPresent() + getTotalAbsent()) + "\n" +
                "\n--- LAST RECORDED STATUS ---\n" +
                " Last Session: " + getTopic() + " on " + getSessionDate() + "\n" +
                " Status: " + getStatus() ;
    }
}
