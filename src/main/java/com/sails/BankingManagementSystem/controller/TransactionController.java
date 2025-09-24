package com.sails.BankingManagementSystem.controller;

import com.sails.BankingManagementSystem.dto.TransactionRequestDTO;
import com.sails.BankingManagementSystem.dto.TransactionRequestDTO;
import com.sails.BankingManagementSystem.dto.TransactionResponseDTO;
import com.sails.BankingManagementSystem.entity.Transaction;
import com.sails.BankingManagementSystem.mapper.TransactionMapper;
import com.sails.BankingManagementSystem.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit/{accountId}")
    public TransactionResponseDTO deposit(@PathVariable Long accountId,
                                          @RequestBody TransactionRequestDTO request){
        return TransactionMapper.toResponseDTO(
                transactionService.deposit(accountId, request.getAmount()));
    }

    @PostMapping("/withdraw/{accountId}")
    public TransactionResponseDTO withdraw(@PathVariable Long accountId,
                                           @RequestBody TransactionRequestDTO request){
        return TransactionMapper.toResponseDTO(
                transactionService.withdraw(accountId, request.getAmount()));
    }

    @PostMapping("/transfer")
    public List<TransactionResponseDTO> transfer(@RequestBody TransactionRequestDTO request){
        return transactionService.transfer(
                        request.getFromAccountId(),
                        request.getToAccountId(),
                        request.getAmount())
                .stream()
                .map(TransactionMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
    @GetMapping("/account/{accountId}")
    public List<TransactionResponseDTO> getAllTransactions(@PathVariable Long accountId){
        return transactionService.getAllTransactionsDTO(accountId);
    }
}
