package com.tracker.model;

import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Student {
    
    private String studentId;
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Roll Number is required")
    private String rollNumber;
    
    private String className;
    private String email;
    private List<Subject> subjects;

    public Student() {
        this.subjects = new ArrayList<>();
    }

    public Student(String name, String rollNumber, String className, String email) {
        this();
        this.name = name;
        this.rollNumber = rollNumber;
        this.className = className;
        this.email = email;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public List<Subject> getSubjects() { return subjects; }
    public void setSubjects(List<Subject> subjects) { this.subjects = subjects; }

    public void addSubject(Subject subject) {
        this.subjects.add(subject);
    }
    
    public void removeSubject(String subjectName) {
        this.subjects.removeIf(s -> s.getSubjectName().equalsIgnoreCase(subjectName));
    }

    public double getTotalMarks() {
        return subjects.stream().mapToDouble(Subject::getMarks).sum();
    }

    public double getAverageMarks() {
        if (subjects.isEmpty()) return 0;
        return getTotalMarks() / subjects.size();
    }
    
    public double getPercentage() {
        if (subjects.isEmpty()) return 0.0;
        return (getTotalMarks() / (subjects.size() * 100)) * 100;
    }

    public double getHighestScore() {
        return subjects.stream().mapToDouble(Subject::getMarks).max().orElse(0.0);
    }

    public double getLowestScore() {
        return subjects.stream().mapToDouble(Subject::getMarks).min().orElse(0.0);
    }

    public String getGrade() {
        double avg = getAverageMarks();
        if (subjects.isEmpty()) return "N/A";
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }

    public boolean isPass() {
        return subjects.isEmpty() ? false : getAverageMarks() >= 50;
    }
}
