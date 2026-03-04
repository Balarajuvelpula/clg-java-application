package com.admission.controller;

import com.admission.model.Student;
import com.admission.model.Course;
import com.admission.service.AdmissionService;
import com.admission.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/admission")
public class AdmissionController {
    
    @Autowired
    private AdmissionService admissionService;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @GetMapping("/apply")
    public String showApplicationForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseRepository.findAll());
        return "application-form";
    }
    
    @PostMapping("/submit")
    public String submitApplication(@Valid @ModelAttribute Student student, 
                                   BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseRepository.findAll());
            return "application-form";
        }
        
        // Check eligibility
        if (!admissionService.checkEligibility(student.getCourse(), student.getPercentage())) {
            model.addAttribute("error", "You are not eligible for this course");
            model.addAttribute("courses", courseRepository.findAll());
            return "application-form";
        }
        
        Student savedStudent = admissionService.applyForAdmission(student);
        model.addAttribute("applicationNumber", savedStudent.getApplicationNumber());
        return "application-success";
    }
    
    @GetMapping("/status/{applicationNumber}")
    public String checkStatus(@PathVariable String applicationNumber, Model model) {
        Student student = studentRepository.findByApplicationNumber(applicationNumber);
        model.addAttribute("student", student);
        return "application-status";
    }
}
