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

import com.example.demo.dto.TrainerDto;
import com.example.demo.entity.Trainer;
import com.example.demo.service.TrainerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/trainer")
@Validated
public class TrainerController {

    @Autowired
    private TrainerService trainerService;

    @PostMapping("/save")
    public ResponseEntity<?> createOrUpdateTrainer(
            @Valid @RequestBody TrainerDto trainerDto) {

        return trainerService.createOrUpdateTrainer(trainerDto);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllTrainers() {
        return trainerService.getAllTrainer();
    }

    @GetMapping("/{trainerId}")
    public ResponseEntity<?> getTrainerById(
            @PathVariable Long trainerId) {

        return trainerService.getTrainerById(trainerId);
    }

    @DeleteMapping("/{trainerId}")
    public ResponseEntity<?> deleteTrainer(
            @PathVariable Long trainerId) {

        return trainerService.deleteTrainer(trainerId);
    }
    @GetMapping("/name/{trainerName}")
    public ResponseEntity<List<Trainer>> getTrainerByName(
            @PathVariable String trainerName) {

        return ResponseEntity.ok(
                trainerService.getTrainerByName(trainerName));
    }
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Trainer>> getTrainerBySpecialization(
            @PathVariable String specialization) {

        return ResponseEntity.ok(
                trainerService.getTrainerBySpecialization(specialization));
    }
}
