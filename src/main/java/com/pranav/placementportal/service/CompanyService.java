package com.pranav.placementportal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.repository.CompanyRepository;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    // Save Company
    public Company saveCompany(Company company) {
        return companyRepository.save(company);
    }

    // Get All Companies
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    // Get Company By ID
    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    // Update Company
    public Company updateCompany(Company company) {
        return companyRepository.save(company);
    }

    // Delete Company
    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);
    }

    // Company Login
    public Company loginCompany(String email, String password) {
        return companyRepository.findByEmailAndPassword(email, password);
    }

    // Total Companies
    public long getCompanyCount() {
        return companyRepository.count();
    }

    // Recent Companies
    public List<Company> getRecentCompanies() {
        return companyRepository.findTop5ByOrderByIdDesc();
    }

}