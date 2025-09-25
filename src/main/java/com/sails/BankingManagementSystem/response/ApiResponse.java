package com.sails.BankingManagementSystem.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor   // generates constructor with all fields
@NoArgsConstructor    // generates no-args constructor
public class ApiResponse<T> {
    private String message;
    private int status;
    private T data;
    private ApiError apiError;
}
