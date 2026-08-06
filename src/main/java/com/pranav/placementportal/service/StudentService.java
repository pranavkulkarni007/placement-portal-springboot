package com.pranav.placementportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pranav.placementportal.entity.Student;
import com.pranav.placementportal.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Save Student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get Student By ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Update Student
    public Student updateStudent(Student student) {
        return studentRepository.save(student);
    }

    // Delete Student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Login Student
    public Student loginStudent(String email, String password) {
        return studentRepository.findByEmailAndPassword(email, password);
    }

    // Total Students
    public long getStudentCount() {
        return studentRepository.count();
    }

    // Recent Students
    public List<Student> getRecentStudents() {
        return studentRepository.findTop5ByOrderByIdDesc();
    }
}