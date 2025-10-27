package com.wellsfargo.counselor.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
@SuppressWarnings("unused")
@Entity
public class Client {
    @Id
    @Column(name = "client_id",updatable = false)
   private UUID clientId;
    @Column(name = "client_name",updatable = false)
    private String clientName;
    @Column(name = "client_mail",updatable = false)
    private String email;
    @Column(name = "phone_number",updatable = false)
    private String phoneNumber;
    @Column(name = "dob",updatable = false)
    private LocalDate dob;
    @Column(name = "created_at",updatable = false)
    private Instant created_at;

    public Client(UUID clientId, String clientName, String email, String phoneNumber, LocalDate dob, Instant created_at) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
        this.created_at = created_at;
    }

    public UUID getClientId() {
        return clientId;
    }

    public void setClientId(UUID clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public Instant getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Instant created_at) {
        this.created_at = created_at;
    }
}
