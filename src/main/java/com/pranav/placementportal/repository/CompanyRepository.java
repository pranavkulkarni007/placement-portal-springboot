package com.pranav.placementportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranav.placementportal.entity.Company;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    // Login
    Company findByEmailAndPassword(String email, String password);

    // Recent Companies
    List<Company> findTop5ByOrderByIdDesc();

}