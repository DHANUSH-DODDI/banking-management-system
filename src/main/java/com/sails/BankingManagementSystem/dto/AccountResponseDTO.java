package com.sails.BankingManagementSystem.dto;

import com.sails.BankingManagementSystem.enums.AccountStatus;
import com.sails.BankingManagementSystem.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AccountResponseDTO {
    private Long accountId;
    private Long accountNumber;
    private AccountType accountType;
    private AccountStatus accountStatus;
    private Long balance;
    private Long customerId; // owner
}
