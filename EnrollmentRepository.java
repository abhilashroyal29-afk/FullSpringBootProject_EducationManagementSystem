package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Student;

import java.util.List;
import java.time.LocalDateTime;



public interface EnrollmentRepository extends JpaRepository<Enrollment, Long>
{
	List<Enrollment> findByStudent(Student student);
	
	List<Enrollment> findByCreateDate(LocalDateTime createDate);

}
