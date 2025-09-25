package com.sails.BankingManagementSystem.controller;

import com.sails.BankingManagementSystem.dto.TransactionRequestDTO;
import com.sails.BankingManagementSystem.dto.TransactionResponseDTO;
import com.sails.BankingManagementSystem.mapper.TransactionMapper;
import com.sails.BankingManagementSystem.response.ApiResponse;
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
    public ApiResponse<TransactionResponseDTO> deposit(@PathVariable Long accountId,
                                                       @RequestBody TransactionRequestDTO request){
        TransactionResponseDTO dto = TransactionMapper.toResponseDTO(
                transactionService.deposit(accountId, request.getAmount()));
        return new ApiResponse<>("Deposit successful", 200, dto, null);
    }


    @PostMapping("/withdraw/{accountId}")
    public ApiResponse<TransactionResponseDTO> withdraw(@PathVariable Long accountId,
                                                        @RequestBody TransactionRequestDTO request){
        TransactionResponseDTO dto = TransactionMapper.toResponseDTO(
                transactionService.withdraw(accountId, request.getAmount()));
        return new ApiResponse<>("Withdrawal successful", 200, dto, null);
    }

    @PostMapping("/transfer")
    public ApiResponse<List<TransactionResponseDTO>> transfer(@RequestBody TransactionRequestDTO request){
        List<TransactionResponseDTO> list = transactionService.transfer(
                        request.getFromAccountId(),
                        request.getToAccountId(),
                        request.getAmount())
                .stream()
                .map(TransactionMapper::toResponseDTO)
                .collect(Collectors.toList());
        return new ApiResponse<>("Transfer successful", 200, list, null);
    }

    @GetMapping("/account/{accountId}")
    public ApiResponse<List<TransactionResponseDTO>> getAllTransactions(@PathVariable Long accountId){
        List<TransactionResponseDTO> transactions = transactionService.getAllTransactionsDTO(accountId);
        return new ApiResponse<>("All transactions fetched", 200, transactions, null);
    }

}
