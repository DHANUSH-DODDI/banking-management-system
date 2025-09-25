package com.sails.BankingManagementSystem.mapper;

import com.sails.BankingManagementSystem.dto.TransactionResponseDTO;
import com.sails.BankingManagementSystem.entity.Transaction;

public class TransactionMapper {

    public static TransactionResponseDTO toResponseDTO(Transaction transaction) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setTransactionId(transaction.getTransactionId());
        dto.setType(String.valueOf(transaction.getType()));
        dto.setAmount(transaction.getAmount());
        dto.setStatus(transaction.getStatus());
        dto.setOriginalBalance(transaction.getOriginalBalance());
        dto.setTransactionDate(transaction.getTransactionDate());
        dto.setAccountId(transaction.getAccount() != null ? transaction.getAccount().getAccountId() : null);
        return dto;
    }
}
