package com.gym.gymapp.repository;

import com.gym.gymapp.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {}
