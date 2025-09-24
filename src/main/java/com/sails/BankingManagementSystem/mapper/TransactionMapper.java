package com.sails.BankingManagementSystem.mapper;

import com.sails.BankingManagementSystem.dto.TransactionResponseDTO;
import com.sails.BankingManagementSystem.entity.Transaction;

public class TransactionMapper {

    public static TransactionResponseDTO toResponseDTO(Transaction transaction) {
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setTransactionId(transaction.getTransactionId());
        dto.setType(transaction.getType());
        dto.setAmount(transaction.getAmount());
        dto.setTransactionDate(transaction.getTransactionDate());
        dto.setStatus(transaction.getStatus());
        dto.setOriginalBalance(transaction.getOriginalBalance());
        dto.setAccountId(transaction.getAccount().getAccountId());
        return dto;
    }
}
