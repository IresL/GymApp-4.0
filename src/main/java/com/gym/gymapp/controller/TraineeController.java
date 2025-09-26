package com.gym.gymapp.controller;

import com.gym.gymapp.dto.TraineeDto;
import com.gym.gymapp.facade.GymFacade;
import io.micrometer.core.instrument.Counter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainees")
public class TraineeController {
    private static final Logger logger = LoggerFactory.getLogger(TraineeController.class);
    private final GymFacade facade;
    private final Counter traineeRequestsCounter;
    public TraineeController(GymFacade facade, Counter traineeRequestsCounter) {
        this.facade = facade; this.traineeRequestsCounter = traineeRequestsCounter;
    }
    @PostMapping
    public ResponseEntity<TraineeDto> create(@RequestBody TraineeDto dto) {
        traineeRequestsCounter.increment();
        logger.info("Creating trainee {}", dto.getUsername());
        return ResponseEntity.ok(facade.createTrainee(dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<TraineeDto> getById(@PathVariable Long id) {
        traineeRequestsCounter.increment();
        return ResponseEntity.ok(facade.getTraineeById(id));
    }
    @GetMapping
    public ResponseEntity<List<TraineeDto>> getAll() {
        traineeRequestsCounter.increment();
        return ResponseEntity.ok(facade.getAllTrainees());
    }
}
