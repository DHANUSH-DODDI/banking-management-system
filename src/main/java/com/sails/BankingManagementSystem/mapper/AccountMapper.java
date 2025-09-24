package com.sails.BankingManagementSystem.mapper;

import com.sails.BankingManagementSystem.dto.AccountRequestDTO;
import com.sails.BankingManagementSystem.dto.AccountResponseDTO;
import com.sails.BankingManagementSystem.entity.Account;
import com.sails.BankingManagementSystem.entity.Customer;

import java.time.LocalDate;

public class AccountMapper {

    // Convert Request DTO -> Entity
    public static Account toEntity(AccountRequestDTO dto, Customer customer) {
        Account account = new Account();
        account.setCustomer(customer); // link account to customer
        account.setAccount_type(dto.getAccountType()); // map DTO to entity
        account.setBalance(dto.getBalance() != null ? dto.getBalance() : 0L); // default 0 if null
        account.setAccount_status(dto.getAccountStatus() != null ? dto.getAccountStatus() : "Active"); // default Active
        account.setCreatedAt(LocalDate.now()); // set creation date
        return account;
    }

    // Convert Entity -> Response DTO
    public static AccountResponseDTO toResponseDTO(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setAccountId(account.getAccountId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBalance(account.getBalance());
        dto.setAccountType(account.getAccount_type()); // map entity to DTO
        dto.setAccountStatus(account.getAccount_status());
        dto.setCustomerId(account.getCustomer().getCustomerId());
        return dto;
    }
}
