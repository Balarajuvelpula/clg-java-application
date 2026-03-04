package com.admission.repository;

import com.admission.model.Student;
import com.admission.model.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByStatus(ApplicationStatus status);
    
    @Query("SELECT s FROM Student s WHERE s.course = :course")
    List<Student> findByCourse(@Param("course") String course);
    
    @Query("SELECT COUNT(s) FROM Student s WHERE s.course = :course AND s.status = 'ACCEPTED'")
    Long countAcceptedStudentsByCourse(@Param("course") String course);
    
    Student findByApplicationNumber(String applicationNumber);
}
