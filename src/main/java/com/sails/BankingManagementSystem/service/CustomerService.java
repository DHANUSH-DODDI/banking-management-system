package com.sails.BankingManagementSystem.service;

import com.sails.BankingManagementSystem.dto.CustomerRequestDTO;
import com.sails.BankingManagementSystem.dto.CustomerResponseDTO;
import com.sails.BankingManagementSystem.entity.Customer;
import com.sails.BankingManagementSystem.exception.CustomerNotFoundException;
import com.sails.BankingManagementSystem.mapper.CustomerMapper;
import com.sails.BankingManagementSystem.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // Create Customer
    public CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO) {
        Customer customer = CustomerMapper.toEntity(requestDTO); // DTO -> Entity
        Customer savedCustomer = customerRepository.save(customer);     // Save in DB
        return CustomerMapper.toResponseDTO(savedCustomer);              // Entity -> ResponseDTO
    }

    // Get Customer by ID
    public CustomerResponseDTO findCustomerById(Long id) throws CustomerNotFoundException {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID " + id));
        return CustomerMapper.toResponseDTO(customer);
    }

    // Get All Customers
    public List<CustomerResponseDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Update Customer
    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO requestDTO) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID " + id));

        if (requestDTO.getFirstName() != null) customer.setFirstName(requestDTO.getFirstName());
        if (requestDTO.getLastName() != null) customer.setLastName(requestDTO.getLastName());
        if (requestDTO.getEmail() != null) customer.setEmail(requestDTO.getEmail());
        if (requestDTO.getPhoneNumber() != null) customer.setPhoneNumber(requestDTO.getPhoneNumber());
        if (requestDTO.getAddress() != null) customer.setAddress(requestDTO.getAddress());

        Customer updatedCustomer = customerRepository.save(customer); //save in db
        return CustomerMapper.toResponseDTO(updatedCustomer);
    }

    // Delete single Customer
    public void deleteCustomerById(Long id) {
        customerRepository.deleteById(id);
    }

    // Delete all Customers
    public void deleteAllCustomers() {
        customerRepository.deleteAll();
    }
}
