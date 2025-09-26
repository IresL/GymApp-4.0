package com.gym.gymapp.repository;

import com.gym.gymapp.entity.Training;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainingRepository extends JpaRepository<Training, Long> {}
