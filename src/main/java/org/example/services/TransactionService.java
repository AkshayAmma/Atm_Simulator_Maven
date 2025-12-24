package org.example.services;

import org.example.model.ATM;
import org.example.model.Account;
import org.example.model.Transaction;
import org.example.model.TransactionType;
import org.example.repository.AccountRepository;
import org.example.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class TransactionService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final ATMService atmService;

    public TransactionService(AccountRepository accountRepository, TransactionRepository transactionRepository, ATMService atmService) {
        this.transactionRepository = transactionRepository;
        this.atmService = atmService;
        this.accountRepository = accountRepository;
    }

    public void withdraw(String atmId, String accNo, BigDecimal amount) {
        Account account = accountRepository.getAccountDetails(accNo);

        if (account == null) throw new RuntimeException("Account Not Found");
        if (account.getBalance().compareTo(amount) < 0) throw new RuntimeException("Insufficient Balance");
        atmService.validateAtmActive(atmId);

        BigDecimal newBalance = account.getBalance().subtract(amount);
        accountRepository.updateAccountBalance(accNo, newBalance);

        atmService.deductCash(atmId, amount);

        Transaction transaction = new Transaction(UUID.randomUUID().toString(),accNo, TransactionType.WITHDRAW, amount, LocalDateTime.now());

        transactionRepository.saveTransaction(transaction);
    }

    public void deposit(String accNo, BigDecimal amount) {
        Account account = accountRepository.getAccountDetails(accNo);

        if (account == null) throw new RuntimeException("Account Not Found");
        BigDecimal newBalance = account.getBalance().add(amount);
        accountRepository.updateAccountBalance(accNo, newBalance);

        Transaction transaction = new Transaction(UUID.randomUUID().toString(),accNo, TransactionType.DEPOSIT, amount, LocalDateTime.now());
        transactionRepository.saveTransaction(transaction);
    }

    public BigDecimal balanceEnquiry(String accNo) {
        BigDecimal balance = accountRepository.getAccountBalance(accNo);

        Transaction transaction = new Transaction(UUID.randomUUID().toString(),accNo, TransactionType.BALANCE_ENQUIRY, balance != null ? balance : BigDecimal.ZERO, LocalDateTime.now());

        transactionRepository.saveTransaction(transaction);
        return balance;
    }
}
