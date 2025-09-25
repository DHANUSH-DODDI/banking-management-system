package com.sails.BankingManagementSystem.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor   // ✅ adds a constructor with all fields
@NoArgsConstructor    // ✅ adds a default no-arg constructor
public class ApiError {
    private int statusCode;
    private String error;
    private String message;
    private String path;
}
