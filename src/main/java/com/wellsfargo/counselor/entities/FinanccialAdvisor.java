package com.wellsfargo.counselor.entities;

import jakarta.persistence.Entity;

import java.time.Instant;
import java.util.UUID;
@Entity
public class FinanccialAdvisor {
    private UUID advisorId;
    private String name;
    private String email;
    private int working_hour;

    public FinanccialAdvisor(String name, UUID advisorId, String email, int working_hour) {
        this.name = name;
        this.advisorId = advisorId;
        this.email = email;
        this.working_hour = working_hour;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getWorking_hour() {
        return working_hour;
    }

    public void setWorking_hour(int working_hour) {
        this.working_hour = working_hour;
    }

    public UUID getAdvisorId() {
        return advisorId;
    }

    public void setAdvisorId(UUID advisorId) {
        this.advisorId = advisorId;
    }
}
