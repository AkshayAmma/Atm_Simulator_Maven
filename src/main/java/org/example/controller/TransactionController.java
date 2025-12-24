package org.example.controller;

import org.example.services.TransactionService;
import org.example.util.InputUtil;

import javax.swing.*;
import java.math.BigDecimal;
import java.security.spec.ECField;

public class TransactionController {
    private final TransactionService transactionService;


    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public void withDrawCash() {
        String atmId = InputUtil.getString("Enter ATM Id: ");
        String accNo = InputUtil.getString("Enter Account Number:  ");
        BigDecimal amount = InputUtil.getBigDecimal("Enter Amount: ");

        try {
            transactionService.withdraw(atmId, accNo, amount);
            System.out.println("Amount Withdrawn Successfully: " + amount);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    public void depositCash() {
        String accNo = InputUtil.getString("Enter Account Number:  ");
        BigDecimal amount = InputUtil.getBigDecimal("Enter Amount: ");

        try {
            transactionService.deposit(accNo, amount);
            System.out.println("Deposited Successfully: "+ amount);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void balanceEnquiry() {
        String accNo = InputUtil.getString("Enter Account Number:  ");

        try {
            BigDecimal balance = transactionService.balanceEnquiry(accNo);
            if (balance != null) {
                System.out.println("Available Cash: " + balance);
            } else System.out.println("No Cash Available");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
