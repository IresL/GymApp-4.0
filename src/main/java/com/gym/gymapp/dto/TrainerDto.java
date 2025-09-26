package com.gym.gymapp.dto;

public class TrainerDto {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String specialization;
    private boolean active;
    public TrainerDto() {}
    public TrainerDto(Long id, String username, String firstName, String lastName, String specialization, boolean active) {
        this.id=id; this.username=username; this.firstName=firstName; this.lastName=lastName; this.specialization=specialization; this.active=active;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
