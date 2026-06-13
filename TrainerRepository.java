package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Trainer;
import java.util.List;


public interface TrainerRepository extends JpaRepository<Trainer, Long>
{
	List<Trainer> findByTrainerName(String trainerName);
	
	List<Trainer> findBySpecialization(String specialization);

}
