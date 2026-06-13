package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EnrollmentDto {
	
	private Long enrollmentId;
	@NotBlank(message="Student Id is Rquired")
	private String studentId;
	
	@NotBlank(message="Course Id is Required")
	private String courseId;

}
