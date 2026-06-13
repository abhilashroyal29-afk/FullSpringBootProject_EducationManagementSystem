package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Student;
import java.util.List;


public interface StudentRepository extends JpaRepository<Student, Long>
{
	List<Student> findByStudentName(String studentName);
	
	List<Student> findByEmail(String email);
	
	List<Student> findByPhone(String phone);
}
