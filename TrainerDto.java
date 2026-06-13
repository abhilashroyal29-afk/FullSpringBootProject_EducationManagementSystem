package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TrainerDto {
	
	private Long trainerId;
	@NotBlank(message="Trainer name is Required")
	private String trainerName;
	
	@NotBlank(message="Specialization is Required")
	private String specialization;

}
