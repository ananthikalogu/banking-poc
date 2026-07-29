package com.paytabs.banking.poc.repository;

import com.paytabs.banking.poc.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}