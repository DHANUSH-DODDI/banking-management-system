package com.sails.BankingManagementSystem.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data  // includes getters, setters, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private String type; // DEPOSIT, WITHDRAW, TRANSFER
    private Long amount;
    private LocalDateTime transactionDate;
    private String status;
    private Long OriginalBalance;


    @ManyToOne
    @JoinColumn(name="account_id")
    @JsonBackReference
    private Account account;
}
