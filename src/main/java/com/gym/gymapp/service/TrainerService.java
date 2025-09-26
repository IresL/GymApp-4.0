package com.gym.gymapp.service;

import com.gym.gymapp.dto.TrainerDto;
import com.gym.gymapp.entity.Trainer;
import com.gym.gymapp.repository.TrainerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainerService {
    private static final Logger logger = LoggerFactory.getLogger(TrainerService.class);
    private final TrainerRepository trainerRepository;
    private final PasswordEncoder passwordEncoder;
    public TrainerService(TrainerRepository trainerRepository, PasswordEncoder passwordEncoder) {
        this.trainerRepository = trainerRepository; this.passwordEncoder = passwordEncoder;
    }
    public TrainerDto create(TrainerDto dto) {
        logger.info("Creating trainer {}", dto.getUsername());
        Trainer t = new Trainer(dto.getUsername(), passwordEncoder.encode("defaultPass123"),
                dto.isActive(), dto.getFirstName(), dto.getLastName(), dto.getSpecialization());
        trainerRepository.save(t);
        dto.setId(t.getId());
        return dto;
    }
    public TrainerDto getById(Long id) {
        Trainer t = trainerRepository.findById(id).orElseThrow(() -> new RuntimeException("Trainer not found"));
        return new TrainerDto(t.getId(), t.getUsername(), t.getFirstName(), t.getLastName(), t.getSpecialization(), t.isActive());
    }
    public List<TrainerDto> getAll() {
        return trainerRepository.findAll().stream()
                .map(t -> new TrainerDto(t.getId(), t.getUsername(), t.getFirstName(), t.getLastName(), t.getSpecialization(), t.isActive()))
                .collect(java.util.stream.Collectors.toList());
    }
}
