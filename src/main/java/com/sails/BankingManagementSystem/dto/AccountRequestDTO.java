package com.sails.BankingManagementSystem.dto;

import com.sails.BankingManagementSystem.enums.AccountStatus;
import com.sails.BankingManagementSystem.enums.AccountType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotNull(message = "Customer ID is required")
    private Long customerId; // link account to a customer

    @NotBlank(message = "Account type is required")
    private AccountType accountType; // e.g., Savings, Current

    @Min(value = 0, message = "Balance must be >= 0")
    private Long balance; // starting balance

    private AccountStatus accountStatus; // optional, default = "Active"
}
