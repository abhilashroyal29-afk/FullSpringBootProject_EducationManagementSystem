package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.Course;
import com.example.demo.entity.Trainer;

import java.util.List;
import com.example.demo.entity.Enrollment;



public interface CourseRepository extends JpaRepository<Course, Long>

{
	@Query("select c from Course c where c.courseName=?1")
	List<Course> findByCourseName(String courseName);
	
	List<Course> findByDuration(String duration);
	
	List<Course> findByTrainer(Trainer trainer);
	
	

}
