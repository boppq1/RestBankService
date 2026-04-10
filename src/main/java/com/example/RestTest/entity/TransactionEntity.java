package com.example.RestTest.entity;

import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="rest_tra")
@Data
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private long id;

    private String senderAccount;
    private String receiverAccount;

    private BigDecimal amount;

    private String type;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
