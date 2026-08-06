package com.pranav.placementportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pranav.placementportal.entity.Admin;
import com.pranav.placementportal.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    // Admin Login
    public Admin loginAdmin(String email, String password) {
        return adminRepository.findByEmailAndPassword(email, password);
    }
}