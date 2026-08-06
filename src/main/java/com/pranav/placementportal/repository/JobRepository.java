package com.pranav.placementportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.entity.Job;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // Company Wise Jobs
    List<Job> findByCompany(Company company);

    // Search by Job Title
    List<Job> findByJobTitleContainingIgnoreCase(String jobTitle);

    // Search by Location
    List<Job> findByLocationContainingIgnoreCase(String location);

    // Recent Jobs
    List<Job> findTop5ByOrderByIdDesc();

}