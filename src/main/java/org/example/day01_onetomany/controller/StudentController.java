package org.example.day01_onetomany.controller;

import org.springframework.web.bind.annotation.*;
import tasks.Day01_OneToMany_StudentCourse.entity.Student;
import tasks.Day01_OneToMany_StudentCourse.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}