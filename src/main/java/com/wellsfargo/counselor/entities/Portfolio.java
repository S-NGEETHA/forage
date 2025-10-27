package com.wellsfargo.counselor.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@SuppressWarnings("unused")
public class Portfolio {
    @Id
    @Column(name = "portfolio_id",updatable = false)
    private UUID portfolio_id;
    @Column(name = "client_id",updatable = false)
    private Client client_id;
    @Column(name = "description",updatable = false)
    private String description;
    @Column(name = "created_at",updatable = false)
    private LocalDate created_at;

    public Portfolio(UUID portfolio_id, Client client_id, String description, LocalDate created_at) {
        this.portfolio_id = portfolio_id;
        this.client_id = client_id;
        this.description = description;
        this.created_at = created_at;
    }

    public UUID getPortfolio_id() {
        return portfolio_id;
    }

    public void setPortfolio_id(UUID portfolio_id) {
        this.portfolio_id = portfolio_id;
    }

    public Client getClient_id() {
        return client_id;
    }

    public void setClient_id(Client client_id) {
        this.client_id = client_id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDate created_at) {
        this.created_at = created_at;
    }
}
