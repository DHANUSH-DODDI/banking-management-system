package com.sails.BankingManagementSystem.controller;

import com.sails.BankingManagementSystem.dto.CustomerRequestDTO;
import com.sails.BankingManagementSystem.dto.CustomerResponseDTO;
import com.sails.BankingManagementSystem.exception.CustomerNotFoundException;
import com.sails.BankingManagementSystem.response.ApiResponse;
import com.sails.BankingManagementSystem.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Get single customer
    @GetMapping("/{id}")
    public ApiResponse<CustomerResponseDTO> findCustomer(@PathVariable @Valid Long id) throws CustomerNotFoundException {
        CustomerResponseDTO dto = customerService.findCustomerById(id);
        return new ApiResponse<>("Customer found", 200, dto, null);
    }

    // Get all customers
    @GetMapping
    public ApiResponse<List<CustomerResponseDTO>> findAllCustomers() {
        List<CustomerResponseDTO> customers = customerService.getAllCustomers();
        return new ApiResponse<>("All customers fetched", 200, customers, null);
    }

    // Create customer
    @PostMapping
    public ApiResponse<CustomerResponseDTO> createCustomer(@RequestBody @Valid CustomerRequestDTO customerRequestDTO) {
        CustomerResponseDTO dto = customerService.createCustomer(customerRequestDTO);
        return new ApiResponse<>("Customer created successfully", 201, dto, null);
    }

    // Update customer
    @PutMapping("/{id}")
    public ApiResponse<CustomerResponseDTO> updateCustomer(@PathVariable Long id,
                                                           @RequestBody @Valid CustomerRequestDTO customerRequestDTO) {
        CustomerResponseDTO dto = customerService.updateCustomer(id, customerRequestDTO);
        return new ApiResponse<>("Customer updated successfully", 200, dto, null);
    }

    // Delete single customer
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCustomer(@PathVariable @Valid Long id) {
        customerService.deleteCustomerById(id);
        return new ApiResponse<>("Customer deleted successfully", 200, null, null);
    }

    // Delete all customers
    @DeleteMapping
    public ApiResponse<Void> deleteAllCustomers() {
        customerService.deleteAllCustomers();
        return new ApiResponse<>("All customers deleted", 200, null, null);
    }
}
