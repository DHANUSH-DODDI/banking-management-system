package com.sails.BankingManagementSystem.controller;

import com.sails.BankingManagementSystem.dto.AccountRequestDTO;
import com.sails.BankingManagementSystem.dto.AccountResponseDTO;
import com.sails.BankingManagementSystem.exception.AccountNotFoundException;
import com.sails.BankingManagementSystem.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // Create
    @PostMapping
    public AccountResponseDTO createAccount(@RequestBody AccountRequestDTO dto) {
        return accountService.createAccount(dto);
    }

    // Get by ID
    @GetMapping("/{id}")
    public AccountResponseDTO getAccount(@PathVariable Long id) throws AccountNotFoundException {
        return accountService.getAccountById(id);
    }

    // Get all
    @GetMapping
    public List<AccountResponseDTO> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    // Update
    @PutMapping("/{id}")
    public AccountResponseDTO updateAccount(@PathVariable Long id, @RequestBody AccountRequestDTO dto) throws AccountNotFoundException {
        return accountService.updateAccount(id, dto);
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
    }

    // Delete all
    @DeleteMapping
    public void deleteAllAccounts() {
        accountService.deleteAllAccounts();
    }

    // Get accounts by customer
    @GetMapping("/customer/{customerId}")
    public List<AccountResponseDTO> getAccountsByCustomer(@PathVariable Long customerId) {
        return accountService.getAccountsByCustomer(customerId);
    }
}
