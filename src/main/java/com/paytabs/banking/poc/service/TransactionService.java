package com.paytabs.banking.poc.service;

import com.paytabs.banking.poc.entity.Transaction;
import com.paytabs.banking.poc.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction createTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsByAccount(Long accountId) {
        return transactionRepository.findAll()
                .stream()
                .filter(transaction -> transaction.getAccountId().equals(accountId))
                .toList();
    }
}