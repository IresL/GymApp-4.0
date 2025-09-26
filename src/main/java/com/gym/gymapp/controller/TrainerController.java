package com.gym.gymapp.controller;

import com.gym.gymapp.dto.TrainerDto;
import com.gym.gymapp.facade.GymFacade;
import io.micrometer.core.instrument.Counter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainers")
public class TrainerController {
    private static final Logger logger = LoggerFactory.getLogger(TrainerController.class);
    private final GymFacade facade;
    private final Counter trainerRequestsCounter;
    public TrainerController(GymFacade facade, Counter trainerRequestsCounter) {
        this.facade = facade; this.trainerRequestsCounter = trainerRequestsCounter;
    }
    @PostMapping
    public ResponseEntity<TrainerDto> create(@RequestBody TrainerDto dto) {
        trainerRequestsCounter.increment();
        logger.info("Creating trainer {}", dto.getUsername());
        return ResponseEntity.ok(facade.createTrainer(dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<TrainerDto> getById(@PathVariable Long id) {
        trainerRequestsCounter.increment();
        return ResponseEntity.ok(facade.getTrainerById(id));
    }
    @GetMapping
    public ResponseEntity<List<TrainerDto>> getAll() {
        trainerRequestsCounter.increment();
        return ResponseEntity.ok(facade.getAllTrainers());
    }
}
