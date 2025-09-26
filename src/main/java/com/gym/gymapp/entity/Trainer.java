package com.gym.gymapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "trainers")
public class Trainer extends User {
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    private String specialization;
    public Trainer() {}
    public Trainer(String username, String password, boolean active, String firstName, String lastName, String specialization) {
        super(username, password, active);
        this.firstName=firstName; this.lastName=lastName; this.specialization=specialization;
    }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
}
