package com.example.demo.service;



import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;


import com.example.demo.dto.TrainerDto;
import com.example.demo.entity.Trainer;


public interface TrainerService {
	
    ResponseEntity<?> createOrUpdateTrainer(TrainerDto Trainerdto);
	
	ResponseEntity<?>getAllTrainer();
	
	
	
	ResponseEntity<?>getTrainerById(Long trainerid);
	
	ResponseEntity<Map<String,String>>deleteTrainer(Long trainerid);

	List<Trainer> getTrainerByName(String trainerName);

	List<Trainer> getTrainerBySpecialization(String specialization);

	

}
