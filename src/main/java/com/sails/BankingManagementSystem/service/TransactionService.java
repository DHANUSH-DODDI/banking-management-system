package com.sails.BankingManagementSystem.service;

import com.sails.BankingManagementSystem.dto.TransactionRequestDTO;
import com.sails.BankingManagementSystem.dto.TransactionResponseDTO;
import com.sails.BankingManagementSystem.entity.Account;
import com.sails.BankingManagementSystem.entity.Transaction;
import com.sails.BankingManagementSystem.enums.TransactionType;
import com.sails.BankingManagementSystem.exception.InsufficientBalanceException;
import com.sails.BankingManagementSystem.mapper.TransactionMapper;
import com.sails.BankingManagementSystem.repository.AccountRepository;
import com.sails.BankingManagementSystem.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    public Transaction deposit(Long accountId, Long amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Long originalBalance = account.getBalance();
        account.setBalance(originalBalance + amount);
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .type(TransactionType.valueOf("DEPOSIT"))
                .amount(amount)
                .OriginalBalance(originalBalance)
                .status("SUCCESS")
                .transactionDate(LocalDateTime.now())
                .account(account)
                .build();

        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction withdraw(Long accountId, Long amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if(account.getBalance() < amount){
            throw new RuntimeException("Insufficient balance");
        }

        Long originalBalance = account.getBalance();
        account.setBalance(originalBalance - amount);
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .type(TransactionType.valueOf("WITHDRAW"))
                .amount(amount)
                .OriginalBalance(originalBalance)
                .status("SUCCESS")
                .transactionDate(LocalDateTime.now())
                .account(account)
                .build();

        return transactionRepository.save(transaction);
    }

    @Transactional
    public List<Transaction> transfer(Long fromAccountId, Long toAccountId, Long amount) {
        Account fromAccount = accountRepository.findById(fromAccountId)
                .orElseThrow(() -> new RuntimeException("From account not found"));

        Account toAccount = accountRepository.findById(toAccountId)
                .orElseThrow(() -> new RuntimeException("To account not found"));

        if(fromAccount.getBalance() < amount){
            throw new RuntimeException("Insufficient balance");
        }

        // Debit source
        Long originalFromBalance = fromAccount.getBalance();
        fromAccount.setBalance(originalFromBalance - amount);
        accountRepository.save(fromAccount);

        Transaction debitTransaction = Transaction.builder()
                .type(TransactionType.valueOf("DEBIT"))
                .amount(amount)
                .OriginalBalance(originalFromBalance)
                .status("SUCCESS")
                .transactionDate(LocalDateTime.now())
                .account(fromAccount)
                .build();
        transactionRepository.save(debitTransaction);

        // Credit destination
        Long originalToBalance = toAccount.getBalance();
        toAccount.setBalance(originalToBalance + amount);
        accountRepository.save(toAccount);

        Transaction creditTransaction = Transaction.builder()
                .type(TransactionType.valueOf("CREDIT"))
                .amount(amount)
                .OriginalBalance(originalToBalance)
                .status("SUCCESS")
                .transactionDate(LocalDateTime.now())
                .account(toAccount)
                .build();
        transactionRepository.save(creditTransaction);

        return List.of(debitTransaction, creditTransaction);
    }

    public List<Transaction> getAllTransactions(Long accountId) {
        return transactionRepository.findByAccountAccountId(accountId);
    }

    public List<TransactionResponseDTO> getAllTransactionsDTO(Long accountId) {
        return getAllTransactions(accountId)
                .stream()
                .map(TransactionMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
