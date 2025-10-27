package com.wellsfargo.counselor.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@SuppressWarnings("unused")
public class Holding {
    @Id
    @Column(name = "holding_id",updatable = false)
    private UUID holding_id;
    @Column(name = "portfolio_id",updatable = false)
    private Portfolio portfolio_id;
    @Column(name = "name",updatable = false)
    private String name;
    @Column(name = "purchase_date",updatable = false)
    private LocalDate purchase_date;
    @Column(name = "price",updatable = false)
    private BigDecimal purchase_price;

    @Column(name = "quantity",updatable = false)
    private BigDecimal quantity;

    public Holding(UUID holding_id, Portfolio portfolio_id, String name, LocalDate purchase_date, BigDecimal purchase_price, BigDecimal quantity) {
        this.holding_id = holding_id;
        this.portfolio_id = portfolio_id;
        this.name = name;
        this.purchase_date = purchase_date;
        this.purchase_price = purchase_price;
        this.quantity = quantity;
    }

    public UUID getHolding_id() {
        return holding_id;
    }

    public void setHolding_id(UUID holding_id) {
        this.holding_id = holding_id;
    }

    public Portfolio getPortfolio_id() {
        return portfolio_id;
    }

    public void setPortfolio_id(Portfolio portfolio_id) {
        this.portfolio_id = portfolio_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getPurchase_date() {
        return purchase_date;
    }

    public void setPurchase_date(LocalDate purchase_date) {
        this.purchase_date = purchase_date;
    }

    public BigDecimal getPurchase_price() {
        return purchase_price;
    }

    public void setPurchase_price(BigDecimal purchase_price) {
        this.purchase_price = purchase_price;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }
}
