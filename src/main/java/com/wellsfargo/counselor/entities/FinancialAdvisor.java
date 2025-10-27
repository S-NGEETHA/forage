package com.wellsfargo.counselor.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;
@Entity
@Table(name = "financial_advisor")
@SuppressWarnings("unused")
public class FinancialAdvisor {
    @Id
    @Column(name = "advisor_id",updatable = false)
    private UUID advisorId;
    @Column(name = "advisor_name",updatable = false)
    private String name;
    @Column(name = "email",updatable = false)
    private String email;
    @Column(name = "working_hour",updatable = false)
    private int working_hour;

    public FinancialAdvisor(String name, UUID advisorId, String email, int working_hour) {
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
