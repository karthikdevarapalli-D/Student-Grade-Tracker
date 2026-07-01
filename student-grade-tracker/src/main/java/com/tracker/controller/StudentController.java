package com.tracker.controller;

import com.tracker.model.Student;
import com.tracker.model.Subject;
import com.tracker.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public String listStudents(@RequestParam(value = "search", required = false) String search, Model model) {
        model.addAttribute("students", studentService.searchStudents(search));
        model.addAttribute("search", search);
        return "students";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Student s = new Student();
        s.getSubjects().add(new Subject("", 0.0));
        model.addAttribute("student", s);
        return "student-form";
    }

    @PostMapping("/new")
    public String createStudent(@Valid @ModelAttribute("student") Student student, BindingResult result, RedirectAttributes redirectAttributes) {
        if (studentService.isRollNumberExists(student.getRollNumber(), null)) {
            result.rejectValue("rollNumber", "error.student", "Roll Number already exists");
        }
        
        if (result.hasErrors()) {
            return "student-form";
        }
        
        student.setStudentId("STU-" + java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        student.getSubjects().removeIf(s -> s == null || s.getSubjectName() == null || s.getSubjectName().trim().isEmpty());
        studentService.addStudent(student);
        redirectAttributes.addFlashAttribute("successMessage", "Student created successfully!");
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Student student = studentService.getStudentById(id);
        if (student == null) return "redirect:/students";
        
        if (student.getSubjects().isEmpty()) {
            student.getSubjects().add(new Subject("", 0.0));
        }
        model.addAttribute("student", student);
        return "student-form";
    }

    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable String id, @Valid @ModelAttribute("student") Student student, BindingResult result, RedirectAttributes redirectAttributes) {
        if (studentService.isRollNumberExists(student.getRollNumber(), id)) {
            result.rejectValue("rollNumber", "error.student", "Roll Number already exists");
        }
        
        if (result.hasErrors()) {
            student.setStudentId(id);
            return "student-form";
        }
        
        student.getSubjects().removeIf(s -> s == null || s.getSubjectName() == null || s.getSubjectName().trim().isEmpty());
        student.setStudentId(id);
        studentService.updateStudent(student);
        
        redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully!");
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable String id, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(id);
        redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully!");
        return "redirect:/students";
    }

    @GetMapping("/{id}")
    public String viewStudent(@PathVariable String id, Model model) {
        Student student = studentService.getStudentById(id);
        if (student == null) return "redirect:/students";
        
        model.addAttribute("student", student);
        if (!model.containsAttribute("newSubject")) {
            model.addAttribute("newSubject", new Subject()); // for the modal form
        }
        return "student-details";
    }
    
    @GetMapping("/{id}/report")
    public String viewReportCard(@PathVariable String id, Model model) {
        Student student = studentService.getStudentById(id);
        if (student == null) return "redirect:/students";
        
        model.addAttribute("student", student);
        return "report";
    }

    @PostMapping("/{id}/subjects")
    public String addSubject(@PathVariable String id, @Valid @ModelAttribute("newSubject") Subject subject, BindingResult result, RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentById(id);
        if (student == null) return "redirect:/students";
        
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.newSubject", result);
            redirectAttributes.addFlashAttribute("newSubject", subject);
            redirectAttributes.addFlashAttribute("addSubjectError", true);
            return "redirect:/students/" + id;
        }
        
        student.addSubject(subject);
        redirectAttributes.addFlashAttribute("successMessage", "Subject added successfully!");
        return "redirect:/students/" + id;
    }
    
    @PostMapping("/{id}/subjects/delete")
    public String deleteSubject(@PathVariable String id, @RequestParam("subjectName") String subjectName, RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentById(id);
        if (student != null) {
            student.removeSubject(subjectName);
            redirectAttributes.addFlashAttribute("successMessage", "Subject deleted successfully!");
        }
        return "redirect:/students/" + id;
    }
    
    @PostMapping("/{id}/subjects/update")
    public String updateSubject(@PathVariable String id, 
                              @RequestParam("oldSubjectName") String oldSubjectName,
                              @RequestParam("subjectName") String subjectName,
                              @RequestParam("marks") double marks, 
                              RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentById(id);
        if (student != null) {
            for (Subject s : student.getSubjects()) {
                if (s.getSubjectName().equalsIgnoreCase(oldSubjectName)) {
                    s.setSubjectName(subjectName);
                    s.setMarks(marks);
                    break;
                }
            }
            redirectAttributes.addFlashAttribute("successMessage", "Subject updated successfully!");
        }
        return "redirect:/students/" + id;
    }
}
