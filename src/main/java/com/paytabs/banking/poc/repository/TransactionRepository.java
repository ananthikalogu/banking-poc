package com.paytabs.banking.poc.repository;

import com.paytabs.banking.poc.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}