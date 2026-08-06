package com.pranav.placementportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.entity.Job;
import com.pranav.placementportal.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    // Save Job
    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    // Get All Jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Pagination
    public Page<Job> getJobsByPage(int pageNo) {

        Pageable pageable = PageRequest.of(pageNo, 5);

        return jobRepository.findAll(pageable);

    }

    // Get Job By ID
    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    // Update Job
    public Job updateJob(Job job) {
        return jobRepository.save(job);
    }

    // Delete Job
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }

    // Company Jobs
    public List<Job> getJobsByCompany(Company company) {
        return jobRepository.findByCompany(company);
    }

    // Search by Job Title
    public List<Job> searchByJobTitle(String jobTitle) {
        return jobRepository.findByJobTitleContainingIgnoreCase(jobTitle);
    }

    // Search by Location
    public List<Job> searchByLocation(String location) {
        return jobRepository.findByLocationContainingIgnoreCase(location);
    }

    // Total Jobs
    public long getJobCount() {
        return jobRepository.count();
    }

    // Recent Jobs
    public List<Job> getRecentJobs() {
        return jobRepository.findTop5ByOrderByIdDesc();
    }

}