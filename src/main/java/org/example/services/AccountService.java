package org.example.services;

import org.example.model.Account;
import org.example.model.Transaction;
import org.example.repository.AccountRepository;
import org.example.repository.TransactionRepository;

import javax.accessibility.AccessibleComponent;
import java.math.BigDecimal;
import java.util.List;

public class AccountService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository,TransactionRepository transactionRepository)
    {
        this.accountRepository=accountRepository;
        this.transactionRepository=transactionRepository;
    }

    public void addAccount(Account account) {
        accountRepository.addAccount(account);
    }

    public void removeAccount(String accNo) {
        Account account = accountRepository.getAccountDetails(accNo);

        if (account == null) throw new RuntimeException("Account Not Found To Delete");
        accountRepository.removeAccount(accNo);
    }

    public void updateAccount(Account account) {
        Account getAccount = accountRepository.getAccountDetails(account.getAccNo());
        if (getAccount == null) throw new RuntimeException("Account Not Found");
        accountRepository.updateAccount(account);

    }

    public Account getAccountDetails(String accNo) {
        Account getAccount = accountRepository.getAccountDetails(accNo);

        if (getAccount == null) throw new RuntimeException("Account Not Found");
        return getAccount;
    }

    public BigDecimal getAccountBalance(String accNo) {
        BigDecimal getBalance = accountRepository.getAccountBalance(accNo);

        if (getBalance == null) throw new RuntimeException("Account Not Found");


        return getBalance;


    }

    public void blockAccount(String accNo) {
        Account account = accountRepository.getAccountDetails(accNo);
        if (account == null) throw new RuntimeException("Account Not Found");
        accountRepository.blockAccount(accNo);

    }
    public void unBlockAccount(String accNo) {
        Account account = accountRepository.getAccountDetails(accNo);
        if (account == null) throw new RuntimeException("Account Not Found");
        accountRepository.unBlockAccount(accNo);

    }

    public List<Transaction> getAccountHistory(String accNo)
    {
        Account account=accountRepository.getAccountDetails(accNo);

        if(account==null) throw new RuntimeException("Account Not Found");

        return transactionRepository.getAllTransaction(accNo);
    }
}

