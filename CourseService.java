package com.example.demo.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.CourseDto;
import com.example.demo.dto.TrainerDto;
import com.example.demo.entity.Course;
import com.example.demo.entity.Trainer;


public interface CourseService {
	

	
   ResponseEntity<?> createOrUpdateCourse(CourseDto coursedto);
	
	ResponseEntity<?>getAllCourses();
	
	
	
	ResponseEntity<?>getCourseById(Long courseId);
	
	

	ResponseEntity<?> deleteCourse(Long courseId);

	List<Course> getCourseByName(String courseName);

	List<Course> getCourseByDuration(String duration);

	List<Course> getCourseByTrainer(Trainer trainer);

	
	
	

}
