package com.gym.gymapp.dto;

import java.time.LocalDate;

public class TraineeDto {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private boolean active;
    public TraineeDto() {}
    public TraineeDto(Long id, String username, String firstName, String lastName, LocalDate dateOfBirth, boolean active) {
        this.id=id; this.username=username; this.firstName=firstName; this.lastName=lastName; this.dateOfBirth=dateOfBirth; this.active=active;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
