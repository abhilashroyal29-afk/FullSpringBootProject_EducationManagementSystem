package com.example.demo.serviceimpl;



import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class StudentServiceImpl implements StudentService 
{
	@Autowired
	private StudentRepository studentrepository;
	
	@Override
	
	public ResponseEntity<StudentDto> createOrUpdateStudent(StudentDto studentdto) {
		log.info("Create/Update Student Request Recieved");
		
		StudentDto response = new StudentDto();
		
		Long studentId = studentdto.getStudentId();
		
		if(studentId==null) {
			Student student =new Student();
			student.setStudentName(studentdto.getStudentName());
			student.setEmail(studentdto.getEmail());
			student.setPhone(studentdto.getPhone());
			Student saveStudent = studentrepository.save(student);
			
			response.setStudentId(saveStudent.getStudentId());
			response.setStudentName(saveStudent.getStudentName());
			response.setEmail(saveStudent.getEmail());
			response.setPhone(saveStudent.getPhone());
			log.info("Student Saved Sucessfully");
			return new ResponseEntity<>(response,HttpStatus.CREATED);
			
		}else {
			
			Student existStudent = studentrepository.findById(studentId).orElse(null);
			if(existStudent == null) {
				throw new ResourceNotFoundException("Student Id Not Found");
			}
			existStudent.setStudentName(studentdto.getStudentName());
			existStudent.setEmail(studentdto.getEmail());
			existStudent.setPhone(studentdto.getPhone());
			
			Student updateStudent = studentrepository.save(existStudent);
			
			response.setStudentId(updateStudent.getStudentId());
			response.setStudentName(updateStudent.getStudentName());
			response.setEmail(updateStudent.getEmail());
			response.setPhone(updateStudent.getPhone());
			log.info("Student Updated Sucessfully");
			return new ResponseEntity<>(response,HttpStatus.OK);
			
		}
	}

	@Override
	public ResponseEntity<?> getAllStudents() {
		log.info("Fetching All Students");
		List<Student> students = studentrepository.findAll();
		if(students.isEmpty()) {
			throw new ResourceNotFoundException("No Studnets Found");
		}
		
		return new ResponseEntity<>(students,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getStudentById(Long studentId) {
		log.info("Fetching Student By Id: {}",studentId);
		Student student = studentrepository.findById(studentId).orElse(null);
		if(student==null) {
			throw new ResourceNotFoundException("Student Not Found");
		}
		
		return new ResponseEntity<>(student,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<Map<String,String>> deleteStudent(Long studentId) {
		log.info("Delete Student Id : {}",studentId);
		Map<String,String> response=new HashMap();
		
		Student student = studentrepository.findById(studentId).orElse(null);
		if(student == null) {
			throw new ResourceNotFoundException("Student Not Found");
		}
		studentrepository.delete(student);
		response.put("message", "Student deleted sucessfully");
		log.info("Student Deleted Sucessfully"); 
		
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	@Override
	public List<Student> getStudentByName(String studentName) {
	    return studentrepository.findByStudentName(studentName);
	}

	@Override
	public List<Student> getStudentByEmail(String email) {
	    return studentrepository.findByEmail(email);
	}

	@Override
	public List<Student> getStudentByPhone(String phone) {
	    return studentrepository.findByPhone(phone);
	}
	

}
