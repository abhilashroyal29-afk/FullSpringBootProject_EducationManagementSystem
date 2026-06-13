package com.example.demo.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.EnrollmentDto;
import com.example.demo.entity.Course;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Student;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.EnrollmentService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService
{
	@Autowired
	private EnrollmentRepository enrollmentRepository;
	
	@Autowired
	private StudentRepository studentrepository;
	
	@Autowired
	private CourseRepository courseRepository;

	@Override
	public ResponseEntity createOrUpdateEnrollment(EnrollmentDto enrollmentdto) {
		log.info("Create/Update Enrollment Request Recieved");
		
		Student student = studentrepository.findById(
                Long.parseLong(enrollmentdto.getStudentId()))
                .orElseThrow(() -> new RuntimeException("Student Not Found"));

        Course course = courseRepository.findById(
                Long.parseLong(enrollmentdto.getCourseId()))
                .orElseThrow(() -> new RuntimeException("Course Not Found"));

        Enrollment enrollment = new Enrollment();

        if(enrollmentdto.getEnrollmentId() != null) {
            enrollment.setEnrollmentId(enrollmentdto.getEnrollmentId());
        }

        enrollment.setStudent(student);
        enrollment.setCourse(course);

        enrollmentRepository.save(enrollment);
        log.info("Enrollment Saved Sucessfully");

        return ResponseEntity.ok("Enrollment Saved Successfully");
    }

	@Override
	public ResponseEntity<?> getAllEnrollments() {
		log.info(" Fetching All Enrollments");
		List<Enrollment> enrollments = enrollmentRepository.findAll();
		if(enrollments.isEmpty()) {
			throw new ResourceNotFoundException("No Enrollments Found");
		}

		
		return new ResponseEntity<>(enrollments,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getEnrollmentById(Long EnrollmentId) {
		log.info("Fetching Enrollment By Id : {}",EnrollmentId);
		Enrollment enrollment = enrollmentRepository.findById(EnrollmentId).orElseThrow(() ->new RuntimeException("Enrollmenet Not Found"));
		return ResponseEntity.ok(enrollment);
	}
		@Override
		public ResponseEntity<?> deleteEnrollment(Long EnrollmentId) {
			log.info("Deleted Enrollment By Id : {}",EnrollmentId);

		    Enrollment enrollment = enrollmentRepository.findById(EnrollmentId)
		            .orElseThrow(() -> new RuntimeException("Enrollment Not Found"));

		    enrollmentRepository.delete(enrollment);

		    return ResponseEntity.ok("Enrollment Deleted Successfully");
		
		
		
	}
		@Override
		public List<Enrollment> getEnrollmentByStudent(Student student) {
		    return enrollmentRepository.findByStudent(student);
		}

		@Override
		public List<Enrollment> getEnrollmentByCreatedDate(LocalDateTime createdDate) {
		    return enrollmentRepository.findByCreateDate(createdDate);
		}

		
		

}
