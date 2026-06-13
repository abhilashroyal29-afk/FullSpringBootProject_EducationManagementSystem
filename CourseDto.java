package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CourseDto {
	private Long courseId;
	@NotBlank(message="Course Name is Required")
	private String courseName;
	
	@NotBlank(message="Duration is Required")
	private String duration;
	
	private Long trainerId;


}
