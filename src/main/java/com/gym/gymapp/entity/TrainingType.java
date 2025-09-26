package com.gym.gymapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "training_types")
public class TrainingType {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    public TrainingType() {}
    public TrainingType(String name) { this.name = name; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
