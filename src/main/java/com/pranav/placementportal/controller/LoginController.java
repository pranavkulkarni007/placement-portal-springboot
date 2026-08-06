package com.pranav.placementportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.pranav.placementportal.entity.Student;
import com.pranav.placementportal.service.StudentService;
import jakarta.servlet.http.HttpSession;
@Controller
public class LoginController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {

        Student student = studentService.loginStudent(email, password);

        if (student != null) {

            session.setAttribute("loggedInStudent", student);

            model.addAttribute("student", student);

            return "dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");
        return "login";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("student", student);

        return "dashboard";
    }
}