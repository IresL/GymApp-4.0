package com.gym.gymapp.facade;

import com.gym.gymapp.dto.TraineeDto;
import com.gym.gymapp.dto.TrainerDto;
import com.gym.gymapp.entity.Training;
import com.gym.gymapp.service.TraineeService;
import com.gym.gymapp.service.TrainerService;
import com.gym.gymapp.service.TrainingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GymFacade {
    private static final Logger logger = LoggerFactory.getLogger(GymFacade.class);
    private final TraineeService traineeService;
    private final TrainerService trainerService;
    private final TrainingService trainingService;
    public GymFacade(TraineeService traineeService, TrainerService trainerService, TrainingService trainingService) {
        this.traineeService = traineeService; this.trainerService = trainerService; this.trainingService = trainingService;
    }
    public TraineeDto createTrainee(TraineeDto dto) { return traineeService.create(dto); }
    public TraineeDto getTraineeById(Long id) { return traineeService.getById(id); }
    public List<TraineeDto> getAllTrainees() { return traineeService.getAll(); }
    public TrainerDto createTrainer(TrainerDto dto) { return trainerService.create(dto); }
    public TrainerDto getTrainerById(Long id) { return trainerService.getById(id); }
    public List<TrainerDto> getAllTrainers() { return trainerService.getAll(); }
    public Training createTraining(Training training) { return trainingService.create(training); }
    public Training getTrainingById(Long id) { return trainingService.getById(id); }
    public List<Training> getAllTrainings() { return trainingService.getAll(); }
}
