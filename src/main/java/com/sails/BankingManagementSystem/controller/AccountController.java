package com.sails.BankingManagementSystem.controller;

import com.sails.BankingManagementSystem.dto.AccountRequestDTO;
import com.sails.BankingManagementSystem.dto.AccountResponseDTO;
import com.sails.BankingManagementSystem.exception.AccountNotFoundException;
import com.sails.BankingManagementSystem.exception.CustomerNotFoundException;
import com.sails.BankingManagementSystem.response.ApiResponse;
import com.sails.BankingManagementSystem.service.AccountService;
import jakarta.validation.Valid;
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
    public ApiResponse<AccountResponseDTO> createAccount(@RequestBody AccountRequestDTO dto) throws CustomerNotFoundException {
        AccountResponseDTO responseDTO = accountService.createAccount(dto);
        return new ApiResponse<>("Account created successfully", 201, responseDTO, null);
    }

    // Get by ID
    @GetMapping("/{id}")
    public ApiResponse<AccountResponseDTO> getAccount(@PathVariable Long id) throws AccountNotFoundException {
        AccountResponseDTO responseDTO = accountService.getAccountById(id);
        return new ApiResponse<>("Account fetched successfully", 200, responseDTO, null);
    }

    // Get all
    @GetMapping
    public ApiResponse<List<AccountResponseDTO>> getAllAccounts() {
        List<AccountResponseDTO> accounts = accountService.getAllAccounts();
        return new ApiResponse<>("All accounts fetched", 200, accounts, null);
    }

    // Update
    @PutMapping("/{id}")
    public ApiResponse<AccountResponseDTO> updateAccount(@PathVariable Long id, @RequestBody @Valid AccountRequestDTO dto) throws AccountNotFoundException {
        AccountResponseDTO responseDTO = accountService.updateAccount(id, dto);

        return new ApiResponse<>("Account updated successfully", 200, responseDTO, null);
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return new ApiResponse<>("Account deleted successfully", 200, null, null);
    }

    // Delete all
    @DeleteMapping
    public ApiResponse<Void> deleteAllAccounts() {
        accountService.deleteAllAccounts();
        return new ApiResponse<>("All accounts deleted", 200, null, null);
    }

    // Get accounts by customer
    @GetMapping("/customer/{customerId}")
    public ApiResponse<List<AccountResponseDTO>> getAccountsByCustomer(@PathVariable Long customerId) {
        List<AccountResponseDTO> accounts = accountService.getAccountsByCustomer(customerId);
        return new ApiResponse<>("Accounts by customer fetched", 200, accounts, null);
    }
}
