package com.pranav.placementportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranav.placementportal.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Login
    Student findByEmailAndPassword(String email, String password);

    // Recent Students
    List<Student> findTop5ByOrderByIdDesc();

}