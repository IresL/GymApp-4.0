package com.gym.gymapp.service;

import com.gym.gymapp.dto.TraineeDto;
import com.gym.gymapp.entity.Trainee;
import com.gym.gymapp.repository.TraineeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TraineeService {
    private static final Logger logger = LoggerFactory.getLogger(TraineeService.class);
    private final TraineeRepository traineeRepository;
    private final PasswordEncoder passwordEncoder;
    public TraineeService(TraineeRepository traineeRepository, PasswordEncoder passwordEncoder) {
        this.traineeRepository = traineeRepository; this.passwordEncoder = passwordEncoder;
    }
    public TraineeDto create(TraineeDto dto) {
        logger.info("Creating trainee {}", dto.getUsername());
        Trainee t = new Trainee(dto.getUsername(), passwordEncoder.encode("defaultPass123"),
                dto.isActive(), dto.getFirstName(), dto.getLastName(), dto.getDateOfBirth());
        traineeRepository.save(t);
        dto.setId(t.getId());
        return dto;
    }
    public TraineeDto getById(Long id) {
        Trainee t = traineeRepository.findById(id).orElseThrow(() -> new RuntimeException("Trainee not found"));
        return new TraineeDto(t.getId(), t.getUsername(), t.getFirstName(), t.getLastName(), t.getDateOfBirth(), t.isActive());
    }
    public List<TraineeDto> getAll() {
        return traineeRepository.findAll().stream()
                .map(t -> new TraineeDto(t.getId(), t.getUsername(), t.getFirstName(), t.getLastName(), t.getDateOfBirth(), t.isActive()))
                .collect(Collectors.toList());
    }
}
