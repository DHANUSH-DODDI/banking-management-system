package com.sails.BankingManagementSystem.repository;

import com.sails.BankingManagementSystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {


}
