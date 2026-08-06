package com.pranav.placementportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pranav.placementportal.entity.Admin;
import com.pranav.placementportal.service.AdminService;
import com.pranav.placementportal.service.ApplicationService;
import com.pranav.placementportal.service.CompanyService;
import com.pranav.placementportal.service.JobService;
import com.pranav.placementportal.service.StudentService;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CompanyService companyService;

    @Autowired
    private JobService jobService;

    @Autowired
    private ApplicationService applicationService;

    // Admin Login Page
    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "admin-login";
    }

    // Admin Login
    @PostMapping("/admin/login")
    public String adminLogin(@RequestParam String email,
                             @RequestParam String password,
                             Model model) {

        Admin admin = adminService.loginAdmin(email, password);

        if (admin != null) {

            // Dashboard Statistics
            model.addAttribute("studentCount", studentService.getStudentCount());
            model.addAttribute("companyCount", companyService.getCompanyCount());
            model.addAttribute("jobCount", jobService.getJobCount());
            model.addAttribute("applicationCount", applicationService.getApplicationCount());

            // Recent Records
            model.addAttribute("recentStudents",
                    studentService.getRecentStudents());

            model.addAttribute("recentCompanies",
                    companyService.getRecentCompanies());

            model.addAttribute("recentJobs",
                    jobService.getRecentJobs());

            model.addAttribute("recentApplications",
                    applicationService.getRecentApplications());

            return "admin-dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");

        return "admin-login";
    }

    // Dashboard Refresh
    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("studentCount", studentService.getStudentCount());
        model.addAttribute("companyCount", companyService.getCompanyCount());
        model.addAttribute("jobCount", jobService.getJobCount());
        model.addAttribute("applicationCount", applicationService.getApplicationCount());

        model.addAttribute("recentStudents",
                studentService.getRecentStudents());

        model.addAttribute("recentCompanies",
                companyService.getRecentCompanies());

        model.addAttribute("recentJobs",
                jobService.getRecentJobs());

        model.addAttribute("recentApplications",
                applicationService.getRecentApplications());

        return "admin-dashboard";
    }

}