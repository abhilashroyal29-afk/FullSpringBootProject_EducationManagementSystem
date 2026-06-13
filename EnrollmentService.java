package com.example.demo.service;



import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;


import com.example.demo.dto.EnrollmentDto;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Student;

public interface EnrollmentService {

	   ResponseEntity<EnrollmentDto> createOrUpdateEnrollment(EnrollmentDto enrollmentdto);
		
		ResponseEntity<?>getAllEnrollments();
		
		
		
		ResponseEntity<?>getEnrollmentById(Long EnrollmentId);
		
		ResponseEntity<?>deleteEnrollment(Long EnrollmentId);

		List<Enrollment> getEnrollmentByStudent(Student student);




		List<Enrollment> getEnrollmentByCreatedDate(LocalDateTime createdDate);


}
