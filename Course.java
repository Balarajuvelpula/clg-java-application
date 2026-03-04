package com.admission.model;

import lombok.Data;
import javax.persistence.*;
import java.util.List;

@Data
@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String duration;
    private Integer seats;
    private Integer availableSeats;
    private Double minimumPercentage;
    private String description;
    
    @OneToMany(mappedBy = "course")
    private List<Student> students;
}
