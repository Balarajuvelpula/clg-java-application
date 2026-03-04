package com.admission.service;

import com.admission.model.Student;
import com.admission.model.Course;
import com.admission.model.ApplicationStatus;
import com.admission.repository.StudentRepository;
import com.admission.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
import java.time.LocalDateTime;

@Service
public class AdmissionService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Transactional
    public Student applyForAdmission(Student student) {
        // Generate unique application number
        student.setApplicationNumber(generateApplicationNumber());
        student.setApplicationDate(LocalDateTime.now());
        student.setStatus(ApplicationStatus.PENDING);
        
        return studentRepository.save(student);
    }
    
    @Transactional
    public Student processApplication(Long studentId, ApplicationStatus status, String remarks) {
        Student student = studentRepository.findById(studentId)
            .orElseThrow(() -> new RuntimeException("Student not found"));
        
        if (status == ApplicationStatus.ACCEPTED) {
            Course course = courseRepository.findByName(student.getCourse());
            if (course != null && course.getAvailableSeats() > 0) {
                course.setAvailableSeats(course.getAvailableSeats() - 1);
                courseRepository.save(course);
            } else {
                throw new RuntimeException("No seats available");
            }
        }
        
        student.setStatus(status);
        return studentRepository.save(student);
    }
    
    public boolean checkEligibility(String courseName, Double percentage) {
        Course course = courseRepository.findByName(courseName);
        return course != null && percentage >= course.getMinimumPercentage();
    }
    
    private String generateApplicationNumber() {
        return "APP" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
