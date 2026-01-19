package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

// Controller: handles HTTP requests/responses

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public Page<Student> getAllStudents(Pageable pageable) {
        return studentService.getAllStudents(pageable);
    }

    @GetMapping("/id/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id)
            .orElseThrow(() -> new RuntimeException("Student not found")); // Added Exception Handling
    }

    @GetMapping("/age/{age}")
    public Page<Student> getStudentsByAge(@PathVariable Integer age, Pageable pageable) {
        return studentService.getStudentsByAge(age, pageable);
    }

    @PostMapping
    public Student createStudent(Student student) {
        return studentService.createStudent(student);
    }

    @DeleteMapping("/id/{id}")
    public void deleteStudentById(@PathVariable Long id) {
        studentService.deleteStudentById(id);
    }
}