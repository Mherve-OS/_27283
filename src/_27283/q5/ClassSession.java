package _27283.q5;

import java.util.Date;

public class ClassSession extends Student {
    private Date sessionDate;
    private String topic;

    public ClassSession(int id, Date createdDate, Date updatedDate, String institutionName, String code, String address, String departmentName, String departmentHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, Date sessionDate, String topic) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age);
        setSessionDate(sessionDate);
        setTopic(topic);
    }


    public Date getSessionDate() {
        return sessionDate;
    }
    public String getTopic() {
        return topic;
    }


    public void setSessionDate(Date sessionDate) {
        if (sessionDate == null) {
            System.out.println("Session date cannot be null.");
        }
        this.sessionDate = sessionDate;
    }
    public void setTopic(String topic) {
        if (topic == null || topic.trim().isEmpty()) {
            System.out.println("Session topic cannot be empty.");
        }
        this.topic = topic;
    }
}
