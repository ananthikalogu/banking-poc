package com.paytabs.banking.poc.repository;

import com.paytabs.banking.poc.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
