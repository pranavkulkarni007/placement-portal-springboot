package com.pranav.placementportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pranav.placementportal.entity.Application;
import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.entity.Job;
import com.pranav.placementportal.entity.Student;
import com.pranav.placementportal.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    // Save Application
    public Application saveApplication(Application application) {
        return applicationRepository.save(application);
    }

    // Get All Applications
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // Get Application By ID
    public Application getApplicationById(Long id) {
        return applicationRepository.findById(id).orElse(null);
    }

    // Delete Application
    public void deleteApplication(Long id) {
        applicationRepository.deleteById(id);
    }

    // Student Applications
    public List<Application> getApplicationsByStudent(Student student) {
        return applicationRepository.findByStudent(student);
    }

    // Company Applications
    public List<Application> getApplicationsByCompany(Company company) {
        return applicationRepository.findByJobCompany(company);
    }

    // Select Student
    public void selectStudent(Long id) {

        Application application = applicationRepository.findById(id).orElse(null);

        if (application != null) {
            application.setStatus("Selected");
            applicationRepository.save(application);
        }
    }

    // Reject Student
    public void rejectStudent(Long id) {

        Application application = applicationRepository.findById(id).orElse(null);

        if (application != null) {
            application.setStatus("Rejected");
            applicationRepository.save(application);
        }
    }

    // Already Applied
    public boolean alreadyApplied(Student student, Job job) {

        Application application =
                applicationRepository.findByStudentAndJob(student, job);

        return application != null;
    }

    // Total Applications
    public long getApplicationCount() {
        return applicationRepository.count();
    }

    // Recent Applications
    public List<Application> getRecentApplications() {
        return applicationRepository.findTop5ByOrderByIdDesc();
    }

}