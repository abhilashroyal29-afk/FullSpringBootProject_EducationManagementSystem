package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.StudentDto;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
@Validated
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public ResponseEntity<?> createOrUpdateStudent(
            @Valid @RequestBody StudentDto studentDto) {

        return studentService.createOrUpdateStudent(studentDto);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<?> getStudentById(
            @PathVariable Long studentId) {

        return studentService.getStudentById(studentId);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<?> deleteStudent(
            @PathVariable Long studentId) {

        return studentService.deleteStudent(studentId);
    }
    @GetMapping("/name/{studentName}")
    public ResponseEntity<List<Student>> getStudentByName(
            @PathVariable String studentName) {
        return ResponseEntity.ok(
                studentService.getStudentByName(studentName));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Student>> getStudentByEmail(
            @PathVariable String email) {
        return ResponseEntity.ok(
                studentService.getStudentByEmail(email));
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<List<Student>> getStudentByPhone(
            @PathVariable String phone) {
        return ResponseEntity.ok(
                studentService.getStudentByPhone(phone));
    }
}
