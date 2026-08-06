package com.pranav.placementportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.entity.Job;
import com.pranav.placementportal.service.JobService;

import jakarta.servlet.http.HttpSession;

@Controller
public class JobController {

    @Autowired
    private JobService jobService;

    // Job Registration Page
    @GetMapping("/job/register")
    public String registerJob(Model model, HttpSession session) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company == null) {
            return "redirect:/company/login";
        }

        model.addAttribute("job", new Job());

        return "job-register";
    }

    // Save Job
    @PostMapping("/job/register")
    public String saveJob(@ModelAttribute Job job,
                          HttpSession session) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company == null) {
            return "redirect:/company/login";
        }

        job.setCompany(company);

        jobService.saveJob(job);

        return "redirect:/jobs";
    }

    // View Jobs with Pagination
    @GetMapping("/jobs")
    public String viewJobs(
            @RequestParam(defaultValue = "0") int page,
            Model model,
            HttpSession session) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company != null) {

            model.addAttribute("jobs",
                    jobService.getJobsByCompany(company));

        } else {

            Page<Job> jobPage = jobService.getJobsByPage(page);

            model.addAttribute("jobs", jobPage.getContent());
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPages", jobPage.getTotalPages());

        }

        return "jobs";
    }

    // Edit Job
    @GetMapping("/job/edit/{id}")
    public String editJob(@PathVariable Long id,
                          Model model,
                          HttpSession session) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company == null) {
            return "redirect:/company/login";
        }

        Job job = jobService.getJobById(id);

        model.addAttribute("job", job);

        return "job-register";
    }

    // Delete Job
    @GetMapping("/job/delete/{id}")
    public String deleteJob(@PathVariable Long id,
                            HttpSession session) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company == null) {
            return "redirect:/company/login";
        }

        jobService.deleteJob(id);

        return "redirect:/jobs";
    }

    // Search Jobs
    @GetMapping("/jobs/search")
    public String searchJobs(@RequestParam String keyword,
                             @RequestParam String searchBy,
                             Model model) {

        List<Job> jobs;

        if (searchBy.equals("title")) {

            jobs = jobService.searchByJobTitle(keyword);

        } else {

            jobs = jobService.searchByLocation(keyword);

        }

        model.addAttribute("jobs", jobs);

        return "jobs";
    }

}