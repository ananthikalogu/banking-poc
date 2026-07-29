package com.paytabs.banking.poc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import java.time.LocalDateTime;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionType;

    private double amount;

    private Long accountId;

    private LocalDateTime transactionDate;

    // Default constructor (required by JPA)
    public Transaction() {
    }

    // Parameterized constructor
    public Transaction(String transactionType, double amount, Long accountId) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.accountId = accountId;
        this.transactionDate = LocalDateTime.now();
    }

    // Automatically set date before saving into database
    @PrePersist
    public void onCreate() {
        if (transactionDate == null) {
            transactionDate = LocalDateTime.now();
        }
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public Long getAccountId() {
        return accountId;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    // Setters

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }
}