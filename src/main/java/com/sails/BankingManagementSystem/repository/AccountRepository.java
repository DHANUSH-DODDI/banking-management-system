package com.sails.BankingManagementSystem.repository;

import com.sails.BankingManagementSystem.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
    Account findByAccountNumber(long account_number);

}