package com.example.mvc.controller;

import com.example.mvc.model.Student;
import com.example.mvc.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class StudentController {
    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/students")
    public String listStudents(Model model) {
        List<Student> students = studentRepository.findAll();
        model.addAttribute("students", students);
        return "students";
    }

    @GetMapping("/students/new")
    public String showStudentForm() {
        return "student_form";
    }

    @PostMapping("/students")
    public String addStudent(@RequestParam String name) {
        Student student = new Student(name);
        studentRepository.save(student);
        return "redirect:/students";
    }
}
