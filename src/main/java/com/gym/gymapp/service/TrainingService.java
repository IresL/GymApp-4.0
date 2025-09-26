package com.gym.gymapp.service;

import com.gym.gymapp.entity.Training;
import com.gym.gymapp.repository.TrainingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingService {
    private static final Logger logger = LoggerFactory.getLogger(TrainingService.class);
    private final TrainingRepository trainingRepository;

    public TrainingService(TrainingRepository trainingRepository) {
        this.trainingRepository = trainingRepository;
    }

    public Training create(Training training) {
        // 🔒 null-safe ლოგირება
        Long traineeId = training != null && training.getTrainee() != null ? training.getTrainee().getId() : null;
        Long trainerId = training != null && training.getTrainer() != null ? training.getTrainer().getId() : null;
        logger.info("Saving training: traineeId={}, trainerId={}", traineeId, trainerId);

        return trainingRepository.save(training);
    }

    public Training getById(Long id) {
        return trainingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Training not found"));
    }

    public List<Training> getAll() {
        return trainingRepository.findAll();
    }
}
