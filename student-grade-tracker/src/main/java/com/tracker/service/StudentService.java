package com.tracker.service;

import com.tracker.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    
    public List<Student> getAllStudents() {
        return students;
    }
    
    public Student getStudentById(String id) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public void addStudent(Student student) {
        students.add(student);
    }
    
    public void updateStudent(Student student) {
        Student existing = getStudentById(student.getStudentId());
        if (existing != null) {
            existing.setName(student.getName());
            existing.setRollNumber(student.getRollNumber());
            existing.setClassName(student.getClassName());
            existing.setEmail(student.getEmail());
        }
    }
    
    public void deleteStudent(String id) {
        students.removeIf(s -> s.getStudentId().equals(id));
    }
    
    public boolean isRollNumberExists(String rollNumber, String excludeStudentId) {
        return students.stream().anyMatch(s -> 
            s.getRollNumber().equalsIgnoreCase(rollNumber) && 
            (excludeStudentId == null || !s.getStudentId().equals(excludeStudentId))
        );
    }
    
    public List<Student> searchStudents(String query) {
        if (query == null || query.trim().isEmpty()) {
            return students;
        }
        String lowerQuery = query.toLowerCase();
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(lowerQuery) || 
                             s.getRollNumber().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }
}
