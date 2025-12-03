package com.car.studentservice.controller;


import com.car.studentservice.entity.Student;
import com.car.studentservice.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        Student createdStudent = studentService.createStudent(student);
        return ResponseEntity.ok(createdStudent);
    }

    @GetMapping("/getByID")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }
    @GetMapping("/getStudentByCourseID/{courseID}")
    public ResponseEntity<List<Student>> getStudentByCourseID(@PathVariable("courseID") Long courseID) {
        List<Student> students = studentService.getStudentByCourseID(courseID);
        return ResponseEntity.ok(students);
    }
}
