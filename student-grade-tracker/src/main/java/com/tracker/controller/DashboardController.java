package com.tracker.controller;

import com.tracker.model.Student;
import com.tracker.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final StudentService studentService;

    public DashboardController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Student> students = studentService.getAllStudents();
        
        int totalStudents = students.size();
        int passedStudents = 0;
        int failedStudents = 0;
        double classTotal = 0;
        double highestScore = 0;
        double lowestScore = Double.MAX_VALUE;
        
        for (Student s : students) {
            classTotal += s.getAverageMarks();
            if (s.isPass()) passedStudents++;
            else failedStudents++;
            
            if (s.getHighestScore() > highestScore) highestScore = s.getHighestScore();
            if (!s.getSubjects().isEmpty() && s.getLowestScore() < lowestScore) lowestScore = s.getLowestScore();
        }
        
        double classAverage = totalStudents > 0 ? (classTotal / totalStudents) : 0.0;
        if (lowestScore == Double.MAX_VALUE) lowestScore = 0.0;
        
        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("classAverage", classAverage);
        model.addAttribute("highestScore", highestScore);
        model.addAttribute("lowestScore", lowestScore);
        model.addAttribute("passedStudents", passedStudents);
        model.addAttribute("failedStudents", failedStudents);
        
        int numRecent = Math.min(5, students.size());
        List<Student> recentStudents = students.subList(students.size() - numRecent, students.size());
        List<Student> reversed = new java.util.ArrayList<>(recentStudents);
        java.util.Collections.reverse(reversed);
        model.addAttribute("recentStudents", reversed);
        
        return "dashboard";
    }
    
    @GetMapping("/summary")
    public String summary(Model model) {
        List<Student> students = studentService.getAllStudents();
        int totalStudents = students.size();
        int passedStudents = 0;
        int failedStudents = 0;
        double classTotal = 0;
        double highestScore = 0;
        double lowestScore = Double.MAX_VALUE;
        int[] gradeDist = new int[6]; // A+, A, B, C, D, F

        for (Student s : students) {
            classTotal += s.getAverageMarks();
            if (s.isPass()) passedStudents++; else failedStudents++;
            
            if (s.getHighestScore() > highestScore) highestScore = s.getHighestScore();
            if (!s.getSubjects().isEmpty() && s.getLowestScore() < lowestScore) lowestScore = s.getLowestScore();
            
            switch(s.getGrade()) {
                case "A+": gradeDist[0]++; break;
                case "A":  gradeDist[1]++; break;
                case "B":  gradeDist[2]++; break;
                case "C":  gradeDist[3]++; break;
                case "D":  gradeDist[4]++; break;
                default:   gradeDist[5]++; break;
            }
        }
        if (lowestScore == Double.MAX_VALUE) lowestScore = 0.0;
        
        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("classAverage", totalStudents > 0 ? (classTotal / totalStudents) : 0.0);
        model.addAttribute("highestScore", highestScore);
        model.addAttribute("lowestScore", lowestScore);
        model.addAttribute("passedStudents", passedStudents);
        model.addAttribute("failedStudents", failedStudents);
        model.addAttribute("gradeDist", gradeDist);
        return "summary";
    }
    
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
