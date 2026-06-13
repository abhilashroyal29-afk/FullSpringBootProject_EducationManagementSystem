package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentDto {
	
	private Long studentId;
	@NotBlank(message="Student Name is Required")
	private String studentName;
	
	@Email(message="Enter Valid Email")
	private String email;
	
	@NotBlank(message="Phone Number is Required")
	private String phone;

}
