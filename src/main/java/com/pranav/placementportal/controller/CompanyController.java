package com.pranav.placementportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.service.CompanyService;

@Controller
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    // Company Registration Page
    @GetMapping("/company/register")
    public String companyRegister(Model model) {

        model.addAttribute("company", new Company());

        return "company-register";
    }

    // Save Company
    @PostMapping("/company/register")
    public String saveCompany(@ModelAttribute Company company) {

        companyService.saveCompany(company);

        return "redirect:/companies";
    }

    // Display All Companies
    @GetMapping("/companies")
    public String viewCompanies(Model model) {

        model.addAttribute("companies", companyService.getAllCompanies());

        return "companies";
    }

    // Edit Company
    @GetMapping("/company/edit/{id}")
    public String editCompany(@PathVariable Long id, Model model) {

        model.addAttribute("company", companyService.getCompanyById(id));

        return "company-register";
    }

    // Delete Company
    @GetMapping("/company/delete/{id}")
    public String deleteCompany(@PathVariable Long id) {

        companyService.deleteCompany(id);

        return "redirect:/companies";
    }
}