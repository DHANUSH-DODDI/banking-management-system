package com.sails.BankingManagementSystem.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TransactionResponseDTO {
    private Long transactionId;
    private String type; // DEBIT, CREDIT, DEPOSIT, WITHDRAW
    private Long amount;
    private LocalDateTime transactionDate;
    private String status;
    private Long originalBalance;
    private Long accountId; // the account related to this transaction
}
