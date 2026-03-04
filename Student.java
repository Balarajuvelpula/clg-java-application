package com.admission.model;

import lombok.Data;
import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(unique = true)
    private String email;
    
    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;
    
    @NotBlank(message = "Address is required")
    private String address;
    
    @NotNull(message = "Date of birth is required")
    private LocalDateTime dateOfBirth;
    
    @NotBlank(message = "Course is required")
    private String course;
    
    private Double percentage;
    
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;
    
    private LocalDateTime applicationDate;
    
    private String applicationNumber;
    
    @PrePersist
    protected void onCreate() {
        applicationDate = LocalDateTime.now();
        status = ApplicationStatus.PENDING;
    }
}
