package com.car.studentservice.service;


import com.car.studentservice.entity.Student;
import com.car.studentservice.repository.StudentRepository;
import org.springframework.stereotype.Service;

import javax.management.RuntimeErrorException;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }
    public List<Student> getStudentByCourseID (Long courseID){
    return  studentRepository.findByCourseID(courseID);
    }
}
