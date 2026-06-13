package com.example.demo.serviceimpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.TrainerDto;
import com.example.demo.entity.Trainer;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.service.TrainerService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;


@Service
@Transactional
@Slf4j
public class TrainerServiceImpl implements TrainerService
{
	@Autowired
	private TrainerRepository trainerRepository;

	@Override
	public ResponseEntity<TrainerDto> createOrUpdateTrainer(TrainerDto Trainerdto) {
		log.info("Trainer Request Recieved");
		
		TrainerDto response = new TrainerDto();
		Long trainerId = Trainerdto.getTrainerId();
		
		if(trainerId==null) {
			Trainer trainer = new Trainer();
			
			trainer.setTrainerName(Trainerdto.getTrainerName());
			trainer.setSpecialization(Trainerdto.getSpecialization());
			Trainer saveTrainer = trainerRepository.save(trainer);
			response.setTrainerId(saveTrainer.getTrainerId());
			response.setTrainerName(saveTrainer.getTrainerName());
			response.setSpecialization(saveTrainer.getSpecialization());
			log.info("Trainer Saved Sucessfully");
			return new ResponseEntity<>(response,HttpStatus.CREATED);
			
		}else {
			Trainer trainer =trainerRepository.findById(trainerId).orElse(null);
			
			if(trainer==null) {
				throw new ResourceNotFoundException("Student Not Found");
			}
			trainer.setTrainerName(Trainerdto.getTrainerName());
			trainer.setSpecialization(Trainerdto.getSpecialization());
			
			Trainer updateTrainer = trainerRepository.save(trainer);
			response.setTrainerId(updateTrainer.getTrainerId());
			response.setTrainerName(updateTrainer.getTrainerName());
			response.setSpecialization(updateTrainer.getSpecialization());
			
			return new ResponseEntity<>(response,HttpStatus.OK);
		}
		
		
		
	}

	@Override
	public ResponseEntity<?> getAllTrainer() {
		log.info("Fetch All Trainers");
		List<Trainer> trainers= trainerRepository.findAll();
		if(trainers.isEmpty()) {
			throw new ResourceNotFoundException("No Trainers Found");
		}
		
		return new ResponseEntity<>(trainers,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getTrainerById(Long trainerid) {
		log.info("Fetching Trainer Bt Id : {}",trainerid);
		Trainer trainer = trainerRepository.findById(trainerid).orElse(null);
		if(trainer==null) {
			throw new ResourceNotFoundException("Trainer Not Found");
		}
		
		return new ResponseEntity<>(trainer,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<Map<String,String>> deleteTrainer(Long trainerid) {
		log.info("Deleting Trainer By Id : {}",trainerid);
		Map<String,String> response = new HashMap();
		
		Trainer trainer = trainerRepository.findById(trainerid).orElse(null);
		if(trainer==null) {
			throw new ResourceNotFoundException("Id Not Found");
		}
		 trainerRepository.delete(trainer);
		 response.put("message","Trainer Deleted Sucessfully");
		
		
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
	@Override
	public List<Trainer> getTrainerByName(String trainerName) {
	    return trainerRepository.findByTrainerName(trainerName);
	}

	@Override
	public List<Trainer> getTrainerBySpecialization(String specialization) {
	    return trainerRepository.findBySpecialization(specialization);
	}


}
