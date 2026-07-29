package com.paytabs.banking.poc.service;

import com.paytabs.banking.poc.entity.Account;
import com.paytabs.banking.poc.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    public Account getAccountById(Long id) {
        Optional<Account> account = accountRepository.findById(id);

        return account.orElse(null);
    }

    public Account deposit(Long accountId, double amount) {

        Account account = accountRepository.findById(accountId)
                .orElse(null);

        if (account != null) {
            account.setBalance(account.getBalance() + amount);
            return accountRepository.save(account);
        }

        return null;
    }

    public Account withdraw(Long accountId, double amount) {

        Account account = accountRepository.findById(accountId)
                .orElse(null);

        if (account != null && account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            return accountRepository.save(account);
        }

        return null;
    }
}