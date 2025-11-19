package _27368.q5;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ClassSession extends Student {
    private LocalDate sessionDate;
    private String topic;

    public ClassSession(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                       String institutionName, String code, String address,
                       String departmentName, String departmentHead,
                       String courseName, String courseCode, int credits,
                       String instructorName, String email, String phone,
                       String studentName, String studentID, int age,
                       LocalDate sessionDate, String topic) {
        super(id, createdDate, updatedDate, institutionName, code, address,
              departmentName, departmentHead, courseName, courseCode, credits,
              instructorName, email, phone, studentName, studentID, age);
        if (sessionDate == null) {
            throw new IllegalArgumentException("Session date must not be null");
        }
        if (topic == null || topic.isEmpty()) {
            throw new IllegalArgumentException("Topic must not be empty");
        }
        this.sessionDate = sessionDate;
        this.topic = topic;
    }

    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(LocalDate sessionDate) {
        if (sessionDate == null) {
            throw new IllegalArgumentException("Session date must not be null");
        }
        this.sessionDate = sessionDate;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        if (topic == null || topic.isEmpty()) {
            throw new IllegalArgumentException("Topic must not be empty");
        }
        this.topic = topic;
    }
}

