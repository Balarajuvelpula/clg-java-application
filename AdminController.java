package com.admission.controller;

import com.admission.model.Student;
import com.admission.model.Course;
import com.admission.model.ApplicationStatus;
import com.admission.service.AdmissionService;
import com.admission.repository.StudentRepository;
import com.admission.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private AdmissionService admissionService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalApplications", studentRepository.count());
        model.addAttribute("pendingApplications", 
            studentRepository.findByStatus(ApplicationStatus.PENDING).size());
        model.addAttribute("acceptedApplications", 
            studentRepository.findByStatus(ApplicationStatus.ACCEPTED).size());
        return "admin/dashboard";
    }
    
    @GetMapping("/applications")
    public String viewApplications(Model model) {
        model.addAttribute("applications", studentRepository.findAll());
        return "admin/applications";
    }
    
    @PostMapping("/process/{id}")
    public String processApplication(@PathVariable Long id, 
                                    @RequestParam ApplicationStatus status) {
        admissionService.processApplication(id, status, "");
        return "redirect:/admin/applications";
    }
    
    @GetMapping("/courses")
    public String manageCourses(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("course", new Course());
        return "admin/courses";
    }
    
    @PostMapping("/courses/add")
    public String addCourse(@ModelAttribute Course course) {
        courseRepository.save(course);
        return "redirect:/admin/courses";
    }
}
