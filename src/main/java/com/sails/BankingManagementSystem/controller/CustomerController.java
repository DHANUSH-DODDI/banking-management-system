package com.sails.BankingManagementSystem.controller;

import com.sails.BankingManagementSystem.dto.CustomerRequestDTO;
import com.sails.BankingManagementSystem.dto.CustomerResponseDTO;
import com.sails.BankingManagementSystem.exception.CustomerNotFoundException;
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

    //  Get single customer
    @GetMapping("/{id}")
    public CustomerResponseDTO findCustomer(@PathVariable Long id) throws CustomerNotFoundException {
        return customerService.findCustomerById(id);
    }

    //  Get all customers
    @GetMapping
    public List<CustomerResponseDTO> findAllCustomers() {
        return customerService.getAllCustomers();
    }

    //  Create customer
    @PostMapping
    public CustomerResponseDTO createCustomer(@RequestBody @Valid CustomerRequestDTO customerRequestDTO) {
        return customerService.createCustomer(customerRequestDTO);
    }

    //  Update customer
    @PutMapping("/{id}")
    public CustomerResponseDTO updateCustomer(@PathVariable Long id,
                                              @RequestBody CustomerRequestDTO customerRequestDTO) {
        return customerService.updateCustomer(id, customerRequestDTO);
    }

    //  Delete single customer
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomerById(id);
    }

    //  Delete all customers
    @DeleteMapping
    public void deleteAllCustomers() {
        customerService.deleteAllCustomers();
    }
}
