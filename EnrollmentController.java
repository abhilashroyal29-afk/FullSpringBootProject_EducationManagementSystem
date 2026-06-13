package com.example.demo.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.EnrollmentDto;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Student;
import com.example.demo.service.EnrollmentService;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/save")
    public ResponseEntity<EnrollmentDto> createOrUpdateEnrollment(
            @RequestBody EnrollmentDto enrollmentDto) {

        return enrollmentService.createOrUpdateEnrollment(enrollmentDto);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllEnrollments() {

        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEnrollmentById(
            @PathVariable Long id) {

        return enrollmentService.getEnrollmentById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEnrollment(
            @PathVariable Long id) {

        return enrollmentService.deleteEnrollment(id);
    }
    @PostMapping("/student")
    public ResponseEntity<List<Enrollment>> getEnrollmentByStudent(
            @RequestBody Student student) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentByStudent(student));
    }
    @GetMapping("/createdDate/{createdDate}")
    public ResponseEntity<List<Enrollment>> getEnrollmentByCreatedDate(
            @PathVariable LocalDateTime createdDate) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentByCreatedDate(createdDate));
    }
}
