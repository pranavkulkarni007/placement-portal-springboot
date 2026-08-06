package com.pranav.placementportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.pranav.placementportal.entity.Application;
import com.pranav.placementportal.entity.Company;
import com.pranav.placementportal.entity.Job;
import com.pranav.placementportal.entity.Student;
import com.pranav.placementportal.service.ApplicationService;
import com.pranav.placementportal.service.JobService;
import com.pranav.placementportal.service.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private JobService jobService;

    // ===========================
    // Apply for Job
    // ===========================
    @GetMapping("/apply/{jobId}")
    public String applyJob(@PathVariable Long jobId,
                           HttpSession session) {

        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/login";
        }

        Job job = jobService.getJobById(jobId);

     // Check if student already applied
     if (applicationService.alreadyApplied(student, job)) {
         return "redirect:/jobs";
     }

     Application application = new Application();

     application.setStudent(student);
     application.setJob(job);
     application.setStatus("Applied");

     applicationService.saveApplication(application);

     return "redirect:/jobs";
    }

    // ===========================
    // My Applications (Student)
    // ===========================
    @GetMapping("/my-applications")
    public String myApplications(Model model,
                                 HttpSession session) {

        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("applications",
                applicationService.getApplicationsByStudent(student));

        return "my-applications";
    }

    // ===========================
    // View Applicants (Company)
    // ===========================
    @GetMapping("/applicants")
    public String viewApplicants(Model model,
                                 HttpSession session) {

        Company company = (Company) session.getAttribute("loggedInCompany");

        if (company == null) {
            return "redirect:/company/login";
        }

        model.addAttribute("applications",
                applicationService.getApplicationsByCompany(company));

        return "applicants";
    }

    // ===========================
    // Select Student
    // ===========================
    @GetMapping("/application/select/{id}")
    public String selectStudent(@PathVariable Long id) {

        applicationService.selectStudent(id);

        return "redirect:/applicants";
    }

    // ===========================
    // Reject Student
    // ===========================
    @GetMapping("/application/reject/{id}")
    public String rejectStudent(@PathVariable Long id) {

        applicationService.rejectStudent(id);

        return "redirect:/applicants";
    }

}