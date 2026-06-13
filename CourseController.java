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

import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Course;
import com.example.demo.entity.Trainer;
import com.example.demo.service.CourseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/course")
@Validated
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/save")
    public ResponseEntity<?> createOrUpdateCourse(
            @Valid @RequestBody CourseDto courseDto) {

        return courseService.createOrUpdateCourse(courseDto);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<?> getCourseById(
            @PathVariable(required = false) Long courseId) {

        return courseService.getCourseById(courseId);
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<?> deleteCourse(
            @PathVariable Long courseId) {

        return courseService.deleteCourse(courseId);
    }
    @GetMapping("/name/{courseName}")
    public ResponseEntity<List<Course>> getCourseByName(
            @PathVariable String courseName) {
        return ResponseEntity.ok(
                courseService.getCourseByName(courseName));
    }
    @GetMapping("/duration/{duration}")
    public ResponseEntity<List<Course>> getCourseByDuration(
            @PathVariable String duration) {
        return ResponseEntity.ok(
                courseService.getCourseByDuration(duration));
    }
    @PostMapping("/trainer")
    public ResponseEntity<List<Course>> getCourseByTrainer(
            @RequestBody Trainer trainer) {
        return ResponseEntity.ok(
                courseService.getCourseByTrainer(trainer));
    }
}
