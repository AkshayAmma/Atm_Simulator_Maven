package org.example.services;

import org.example.model.Account;
import org.example.repository.AccountRepository;

public class AuthService {
    private final AccountRepository accountRepository;

    public AuthService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }


    public boolean authenticate(String accNo, long pin) {
        Account account = accountRepository.getAccountDetails(accNo);

        if (account == null) {
            throw new RuntimeException("Account Not Found");
        }

        if (account.isBlocked()) {
            throw new RuntimeException("Account is Blocked");
        }

        if (account.getPin() != pin) {
            throw new RuntimeException("Invalid Pin");
        }
        return true;
    }
}
