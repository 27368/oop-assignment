package _27368.q5;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class AttendanceMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("27368==========================================");
        System.out.println("27368   ATTENDANCE MANAGEMENT SYSTEM");
        System.out.println("27368   Student ID: 27368");
        System.out.println("27368==========================================\n");

        try {
            System.out.println("27368Enter Entity Details:");
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            LocalDateTime now = LocalDateTime.now();
            
            System.out.println("27368\nEnter Institution Details:");
            System.out.print("Institution Name: ");
            String institutionName = scanner.nextLine();
            System.out.print("Code (≥3 chars): ");
            String code = scanner.nextLine();
            System.out.print("Address: ");
            String address = scanner.nextLine();
            
            System.out.println("27368\nEnter Department Details:");
            System.out.print("Department Name: ");
            String departmentName = scanner.nextLine();
            System.out.print("Department Head: ");
            String departmentHead = scanner.nextLine();
            
            System.out.println("27368\nEnter Course Details:");
            System.out.print("Course Name: ");
            String courseName = scanner.nextLine();
            System.out.print("Course Code: ");
            String courseCode = scanner.nextLine();
            System.out.print("Credits (>0): ");
            int credits = Integer.parseInt(scanner.nextLine());
            
            System.out.println("27368\nEnter Instructor Details:");
            System.out.print("Instructor Name: ");
            String instructorName = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Phone (10 digits): ");
            String phone = scanner.nextLine();
            
            System.out.println("27368\nEnter Student Details:");
            System.out.print("Student Name: ");
            String studentName = scanner.nextLine();
            System.out.print("Student ID: ");
            String studentID = scanner.nextLine();
            System.out.print("Age (>0): ");
            int age = Integer.parseInt(scanner.nextLine());
            
            System.out.println("27368\nEnter Class Session Details:");
            System.out.print("Session Date (YYYY-MM-DD): ");
            LocalDate sessionDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Topic: ");
            String topic = scanner.nextLine();
            
            System.out.println("27368\nEnter Attendance Record Details:");
            System.out.print("Student ID (for record): ");
            String studentIDRecord = scanner.nextLine();
            System.out.print("Session ID: ");
            String sessionID = scanner.nextLine();
            System.out.print("Status (Present/Absent): ");
            String status = scanner.nextLine();
            
            System.out.println("27368\nEnter Leave Request Details:");
            System.out.print("Request Date (YYYY-MM-DD): ");
            LocalDate requestDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Reason: ");
            String reason = scanner.nextLine();
            System.out.print("Approved (true/false): ");
            boolean approved = Boolean.parseBoolean(scanner.nextLine());
            
            System.out.println("27368\nEnter Attendance Summary Details:");
            System.out.print("Report Date (YYYY-MM-DD): ");
            LocalDate reportDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Total Present: ");
            int totalPresent = Integer.parseInt(scanner.nextLine());
            System.out.print("Total Absent: ");
            int totalAbsent = Integer.parseInt(scanner.nextLine());
            System.out.print("Total Sessions: ");
            int totalSessions = Integer.parseInt(scanner.nextLine());
            
            AttendanceSummary summary = new AttendanceSummary(
                id, now, now, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, studentIDRecord, sessionID, status,
                requestDate, reason, approved, reportDate, totalPresent, totalAbsent, totalSessions
            );
            
            System.out.println("27368\n\n========== ALL INSERTED DATA ==========");
            System.out.println("27368ID: " + summary.getId());
            System.out.println("27368Institution: " + summary.getInstitutionName() + " (" + summary.getCode() + ")");
            System.out.println("27368Address: " + summary.getAddress());
            System.out.println("27368Department: " + summary.getDepartmentName());
            System.out.println("27368Department Head: " + summary.getDepartmentHead());
            System.out.println("27368Course: " + summary.getCourseName() + " (" + summary.getCourseCode() + ")");
            System.out.println("27368Credits: " + summary.getCredits());
            System.out.println("27368Instructor: " + summary.getInstructorName());
            System.out.println("27368Email: " + summary.getEmail());
            System.out.println("27368Phone: " + summary.getPhone());
            System.out.println("27368Student: " + summary.getStudentName() + " (ID: " + summary.getStudentID() + ")");
            System.out.println("27368Age: " + summary.getAge());
            System.out.println("27368Session Date: " + summary.getSessionDate());
            System.out.println("27368Topic: " + summary.getTopic());
            System.out.println("27368Student ID (Record): " + summary.getStudentIDRecord());
            System.out.println("27368Session ID: " + summary.getSessionID());
            System.out.println("27368Status: " + summary.getStatus());
            System.out.println("27368Request Date: " + summary.getRequestDate());
            System.out.println("27368Reason: " + summary.getReason());
            System.out.println("27368Approved: " + summary.isApproved());
            System.out.println("27368Report Date: " + summary.getReportDate());
            System.out.println("27368Total Present: " + summary.getTotalPresent());
            System.out.println("27368Total Absent: " + summary.getTotalAbsent());
            System.out.println("27368Total Sessions: " + summary.getTotalSessions());
            
            double attendanceRate = summary.generateSummary();
            System.out.println("27368\n========== ATTENDANCE SUMMARY ==========");
            System.out.println("27368Attendance Rate: " + String.format("%.2f", attendanceRate) + "%");
            System.out.println("27368Formula: (Total Present / Total Sessions) × 100");
            System.out.println("27368Calculation: (" + summary.getTotalPresent() + " / " + summary.getTotalSessions() + ") × 100 = " + String.format("%.2f", attendanceRate) + "%");
            System.out.println("27368========================================\n");
            
        } catch (Exception e) {
            System.out.println("27368Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

