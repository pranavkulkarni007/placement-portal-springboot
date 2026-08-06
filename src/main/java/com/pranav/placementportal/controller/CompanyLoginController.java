package com.pranav.placementportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.service.CompanyService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CompanyLoginController {

    @Autowired
    private CompanyService companyService;

    @GetMapping("/company/login")
    public String companyLoginPage() {
        return "company-login";
    }

    @PostMapping("/company/login")
    public String companyLogin(@RequestParam String email,
                               @RequestParam String password,
                               Model model,
                               HttpSession session) {

        Company company = companyService.loginCompany(email, password);

        if (company != null) {

            session.setAttribute("loggedInCompany", company);

            model.addAttribute("company", company);

            return "redirect:/company/dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");

        return "company-login";
    }

    // Company Dashboard
    @GetMapping("/company/dashboard")
    public String companyDashboard(HttpSession session, Model model) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company == null) {
            return "redirect:/company/login";
        }

        model.addAttribute("company", company);

        return "company-dashboard";
    }

    // Company Logout
    @GetMapping("/company/logout")
    public String companyLogout(HttpSession session) {

        session.invalidate();

        return "redirect:/company/login";
    }
    @GetMapping("/company/profile")
    public String companyProfile(HttpSession session, Model model) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company == null) {
            return "redirect:/company/login";
        }

        model.addAttribute("company", company);

        return "company-profile";
    }
}