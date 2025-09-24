package com.sails.BankingManagementSystem.mapper;

import com.sails.BankingManagementSystem.dto.CustomerRequestDTO;
import com.sails.BankingManagementSystem.dto.CustomerResponseDTO;
import com.sails.BankingManagementSystem.entity.Customer;

public class CustomerMapper {

    // Convert Request DTO -> Entity
    public static Customer toEntity(CustomerRequestDTO dto) {
        Customer customer = new Customer();
        customer.setFirstName(dto.getFirstName());
        customer.setLastName(dto.getLastName());
        customer.setPhoneNumber(dto.getPhoneNumber());
        customer.setAddress(dto.getAddress());
        customer.setEmail(dto.getEmail());
        return customer;
    }

    // Convert Entity -> Response DTO
    public static CustomerResponseDTO toResponseDTO(Customer customer) {
        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setCustomerId(customer.getCustomerId()); // map entity id -> customerId
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setPhoneNumber(customer.getPhoneNumber());
        dto.setAddress(customer.getAddress());
        dto.setEmail(customer.getEmail());
        return dto;
    }
}
