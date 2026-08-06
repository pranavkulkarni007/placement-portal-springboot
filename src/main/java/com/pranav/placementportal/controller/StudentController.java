package com.pranav.placementportal.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.pranav.placementportal.entity.Student;
import com.pranav.placementportal.service.EmailService;
import com.pranav.placementportal.service.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private EmailService emailService;

    // Registration Page
    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("student", new Student());

        return "register";
    }

    // Save Student + Send Welcome Email
    @PostMapping("/register")
    public String saveStudent(@ModelAttribute Student student) {

        studentService.saveStudent(student);

        String subject = "Welcome to Placement Portal";

        String body =
                "Hello " + student.getFullName() + ",\n\n"
                + "Welcome to Placement Portal.\n\n"
                + "Your account has been created successfully.\n\n"
                + "You can now login and apply for jobs.\n\n"
                + "Thank You.\n"
                + "Placement Portal Team";

        emailService.sendEmail(
                student.getEmail(),
                subject,
                body
        );

        return "redirect:/students";
    }

    // View Students
    @GetMapping("/students")
    public String viewStudents(Model model) {

        model.addAttribute("students", studentService.getAllStudents());

        return "students";
    }

    // Edit Student
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {

        Student student = studentService.getStudentById(id);

        model.addAttribute("student", student);

        return "register";
    }

    // Delete Student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return "redirect:/students";
    }

    // Upload Resume Page
    @GetMapping("/student/uploadResume")
    public String uploadResumePage(HttpSession session) {

        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/login";
        }

        return "upload-resume";
    }

    // Upload Resume
    @PostMapping("/student/uploadResume")
    public String uploadResume(@RequestParam("resume") MultipartFile file,
                               HttpSession session) throws IOException {

        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/login";
        }

        String uploadDir = "C:/ResumeUploads/";

        File directory = new File(uploadDir);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = student.getId() + "_" + file.getOriginalFilename();

        File destination = new File(directory, fileName);

        file.transferTo(destination);

        student.setResume(fileName);

        studentService.saveStudent(student);

        return "redirect:/dashboard";
    }

    // Download Resume
    @GetMapping("/resume/download/{id}")
    public ResponseEntity<Resource> downloadResume(@PathVariable Long id) throws IOException {

        Student student = studentService.getStudentById(id);

        if (student == null || student.getResume() == null) {
            return ResponseEntity.notFound().build();
        }

        String uploadDir = "C:/ResumeUploads/";

        Path path = Paths.get(uploadDir).resolve(student.getResume());

        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    // View Resume
    @GetMapping("/resume/view/{id}")
    public ResponseEntity<Resource> viewResume(@PathVariable Long id) throws IOException {

        Student student = studentService.getStudentById(id);

        if (student == null || student.getResume() == null) {
            return ResponseEntity.notFound().build();
        }

        String uploadDir = "C:/ResumeUploads/";

        Path path = Paths.get(uploadDir).resolve(student.getResume());

        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    // Student Profile
    @GetMapping("/student/profile")
    public String studentProfile(HttpSession session, Model model) {

        Student student = (Student) session.getAttribute("loggedInStudent");

        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("student", student);

        return "student-profile";
    }

}