package com.gym.gymapp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "trainees")
public class Trainee extends User {
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    private LocalDate dateOfBirth;
    public Trainee() {}
    public Trainee(String username, String password, boolean active, String firstName, String lastName, LocalDate dateOfBirth) {
        super(username, password, active);
        this.firstName=firstName; this.lastName=lastName; this.dateOfBirth=dateOfBirth;
    }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
}
