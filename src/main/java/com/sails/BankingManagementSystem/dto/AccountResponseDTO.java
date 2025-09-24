package com.sails.BankingManagementSystem.dto;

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
    private String accountType;
    private String accountStatus;
    private Long balance;
    private Long customerId; // owner
}
