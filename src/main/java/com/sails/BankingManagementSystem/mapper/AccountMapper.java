package com.sails.BankingManagementSystem.mapper;

import com.sails.BankingManagementSystem.dto.AccountRequestDTO;
import com.sails.BankingManagementSystem.dto.AccountResponseDTO;
import com.sails.BankingManagementSystem.entity.Account;
import com.sails.BankingManagementSystem.entity.Customer;
import com.sails.BankingManagementSystem.enums.AccountStatus;
import com.sails.BankingManagementSystem.enums.AccountType;

import java.time.LocalDate;

public class AccountMapper {

    // Convert Request DTO -> Entity
    public static Account toEntity(AccountRequestDTO dto, Customer customer) {
        Account account = new Account();
        account.setCustomer(customer); // link account to customer
        account.setAccount_type(dto.getAccountType()); // use enum
        account.setBalance(dto.getBalance() != null ? dto.getBalance() : 0L); // default 0 if null
        account.setAccount_status(AccountStatus.valueOf(String.valueOf(dto.getAccountStatus() != null ? dto.getAccountStatus() : AccountStatus.ACTIVE))); // default ACTIVE
        account.setCreatedAt(LocalDate.now()); // set creation date
        return account;
    }

    // Convert Entity -> Response DTO
    public static AccountResponseDTO toResponseDTO(Account account) {
        AccountResponseDTO dto = new AccountResponseDTO();
        dto.setAccountId(account.getAccountId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBalance(account.getBalance());
        dto.setAccountType(account.getAccount_type()); // map enum
        dto.setAccountStatus(AccountStatus.valueOf(String.valueOf(account.getAccount_status()))); // map enum
        dto.setCustomerId(account.getCustomer() != null ? account.getCustomer().getCustomerId() : null);
        return dto;
    }
}
