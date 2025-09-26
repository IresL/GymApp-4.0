package com.gym.gymapp.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trainings")
public class Training {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) @JoinColumn(name="trainee_id", nullable=false)
    private Trainee trainee;
    @ManyToOne(optional = false) @JoinColumn(name="trainer_id", nullable=false)
    private Trainer trainer;
    @ManyToOne(optional = false) @JoinColumn(name="training_type_id", nullable=false)
    private TrainingType trainingType;
    @Column(nullable=false)
    private LocalDateTime trainingDate;
    @Column(nullable=false)
    private int durationMinutes;
    public Training() {}
    public Training(Trainee trainee, Trainer trainer, TrainingType trainingType, LocalDateTime trainingDate, int durationMinutes) {
        this.trainee=trainee; this.trainer=trainer; this.trainingType=trainingType; this.trainingDate=trainingDate; this.durationMinutes=durationMinutes;
    }
    public Long getId() { return id; }
    public Trainee getTrainee() { return trainee; }
    public void setTrainee(Trainee trainee) { this.trainee = trainee; }
    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }
    public TrainingType getTrainingType() { return trainingType; }
    public void setTrainingType(TrainingType trainingType) { this.trainingType = trainingType; }
    public LocalDateTime getTrainingDate() { return trainingDate; }
    public void setTrainingDate(LocalDateTime trainingDate) { this.trainingDate = trainingDate; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
}
