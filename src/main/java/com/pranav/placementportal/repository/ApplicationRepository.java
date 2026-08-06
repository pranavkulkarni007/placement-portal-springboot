package com.pranav.placementportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranav.placementportal.entity.Application;
import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.entity.Job;
import com.pranav.placementportal.entity.Student;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // Student Applications
    List<Application> findByStudent(Student student);

    // Company Applications
    List<Application> findByJobCompany(Company company);

    // Already Applied Check
    Application findByStudentAndJob(Student student, Job job);

    // Recent Applications
    List<Application> findTop5ByOrderByIdDesc();

}