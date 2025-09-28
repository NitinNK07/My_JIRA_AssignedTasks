package org.example.day01_onetomany.service;
import org.springframework.stereotype.Service;
import tasks.Day01_OneToMany_StudentCourse.entity.Student;
import tasks.Day01_OneToMany_StudentCourse.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
