package com.example.demo.service;


import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;


public interface StudentService {
	
	ResponseEntity<?> createOrUpdateStudent(StudentDto studentdto);
	
	ResponseEntity<?>getAllStudents();
	
	
	
	ResponseEntity<?>getStudentById(Long studentId);
	
	ResponseEntity<Map<String,String>>deleteStudent(Long studentId);

	List<Student> getStudentByName(String studentName);

	List<Student> getStudentByEmail(String email);

	List<Student> getStudentByPhone(String phone);
	
	

}
