package com.sails.BankingManagementSystem.service;

import com.sails.BankingManagementSystem.dto.AccountRequestDTO;
import com.sails.BankingManagementSystem.dto.AccountResponseDTO;
import com.sails.BankingManagementSystem.entity.Account;
import com.sails.BankingManagementSystem.entity.Customer;
import com.sails.BankingManagementSystem.exception.AccountNotFoundException;
import com.sails.BankingManagementSystem.mapper.AccountMapper;
import com.sails.BankingManagementSystem.repository.AccountRepository;
import com.sails.BankingManagementSystem.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private CustomerRepository customerRepository;

    @Transactional
    public AccountResponseDTO createAccount(AccountRequestDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId()).orElseThrow(()->new RuntimeException("Customer Not Found"));
        Account account = AccountMapper.toEntity(dto,customer);
        Account saved = accountRepository.save(account);
        return AccountMapper.toResponseDTO(saved);
    }
    // Get single account
    public AccountResponseDTO getAccountById(Long id) throws AccountNotFoundException {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
        return AccountMapper.toResponseDTO(account);
    }

    // Get all accounts
    public List<AccountResponseDTO> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(AccountMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Update account
    public AccountResponseDTO updateAccount(Long id, AccountRequestDTO dto) throws AccountNotFoundException {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (dto.getAccountType() != null) account.setAccount_type(dto.getAccountType());
        if (dto.getBalance() != null) account.setBalance(dto.getBalance());
        if (dto.getAccountStatus() != null) account.setAccount_status(dto.getAccountStatus());

        Account updated = accountRepository.save(account);
        return AccountMapper.toResponseDTO(updated);
    }

    // Delete account
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    // Delete all accounts
    public void deleteAllAccounts() {
        accountRepository.deleteAll();
    }

    // Get accounts by customer
    public List<AccountResponseDTO> getAccountsByCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return customer.getAccounts().stream()
                .map(AccountMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
