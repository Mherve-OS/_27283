package _27283.q5;

import java.util.Scanner;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Date now = new Date();

        // Pre-set Institutional and Course Data
        String institutionName = "Adiventsity University of central Africa";
        String instCode = "AUCA";
        String address = "1 University Ave";
        String deptName = "Software Engineering";
        String deptHead = "Dr. jason";
        String courseName = "Object-Oriented Programming";
        String courseCode = "INSY8223";
        int credits = 3;
        String instructorName = "Prof. Ivan Bisengimana";
        String instEmail = "ivanbi@gmail.com";
        String instPhone = "1234567890";
        String studentName = " Herve Muyoboke";
        String studentID = "27283";
        int studentAge = 23;
        String sessionTopic = "Inheritance";
        String sessionID = "SESS001";

        // request data
        String leaveReason = "Doctor's Appointment";
        boolean leaveApproved = true;

        System.out.println("\n ID:27283 - 5. ATTENDANCE MANAGEMENT SYSTEM ");
        System.out.println("----------------------------------------------");
        System.out.println("Course: " + courseName + " (" + courseCode + ")");
        System.out.println("Student: " + studentName + " (ID: " + studentID + ")\n");


        // Get User Data via Scanner
        System.out.print("Enter attendance status for session '" + sessionTopic + "' (Present/Absent): ");
        String attendanceStatus = scanner.nextLine();

        System.out.print("Enter total sessions attended: ");
        int totalPresent = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter total sessions missed: ");
        int totalAbsent = Integer.parseInt(scanner.nextLine());

        // We update the totals based on today's input
        if (attendanceStatus.equalsIgnoreCase("Present")) {
            totalPresent++;
        } else if (attendanceStatus.equalsIgnoreCase("Absent")) {
            totalAbsent++;
        }

        System.out.println();


        AttendanceSummary summary = new AttendanceSummary(1, now, now, institutionName, instCode, address, deptName, deptHead, courseName, courseCode, credits, instructorName, instEmail, instPhone, studentName, studentID, studentAge, now, sessionTopic, sessionID, attendanceStatus, now, leaveReason, leaveApproved, now, totalPresent, totalAbsent);


        double attendancePercentage = summary.generateSummary();

        System.out.println("\n...Generating Report...\n");
        System.out.println(summary.toString()); // Print the summary

        System.out.println("\n --- SUMMARY PERCENTAGE ---");
        System.out.println(" Attendance: " + String.format("%.2f", attendancePercentage) + "%\n");

        scanner.close();
    }
}
