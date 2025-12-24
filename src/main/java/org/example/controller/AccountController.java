package org.example.controller;


import org.example.model.Account;
import org.example.model.Transaction;
import org.example.services.AccountService;
import org.example.util.InputUtil;

import java.math.BigDecimal;
import java.util.List;

public class AccountController
{
    private final AccountService accountService;

    public AccountController(AccountService accountService)
    {
        this.accountService=accountService;
    }

    public void createAccount()
    {
        String accNo= InputUtil.getString("Enter Account Number: ");
        String accHolderName=InputUtil.getString("Enter Account Holder Name: ");
        long pin=InputUtil.getLong("Enter Pin: ");
        BigDecimal balance=InputUtil.getBigDecimal("Enter Balance: ");
        boolean blocked=InputUtil.getBoolean("Is Account Blocked: ");


        accountService.addAccount(new Account(accNo,accHolderName,pin,balance,blocked));
        System.out.println("Account Created Successfully!");

    }

    public void deleteAccount()
    {
        String accNo=InputUtil.getString("Enter Account Number: ");

        try
        {
            accountService.removeAccount(accNo);
            System.out.println("Account Removed Successfully");
        }catch(RuntimeException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void updateAccount()
    {
        String accNo= InputUtil.getString("Enter Account Number: ");
        String accHolderName=InputUtil.getString("Enter Account Holder Name: ");
        long pin=InputUtil.getLong("Enter Pin: ");
        BigDecimal balance=InputUtil.getBigDecimal("Enter Balance: ");
        boolean blocked=InputUtil.getBoolean("Is Account Blocked: ");

       try{
           accountService.updateAccount(new Account(accNo,accHolderName,pin,balance,blocked));
           System.out.println("Account Updated Successfully!");
       }catch (Exception e)
       {
           System.out.println(e.getMessage());
       }
    }

    public void getAccountDetails()
    {
        String accNo=InputUtil.getString("Enter Account No: ");

       try
       {
           System.out.println("Account Details Are: ");
           System.out.println(accountService.getAccountDetails(accNo));

       }catch (Exception e)
       {
           System.out.println(e.getMessage());
       }
    }

    public void getAccountBalance()
    {
        String accNo=InputUtil.getString("Enter Account Number: ");

       try
       {
           System.out.println("Available Balance For Account Number "+accNo+" is: ");
           System.out.println(accountService.getAccountBalance(accNo));
       }catch (RuntimeException e)
       {
           System.out.println(e.getMessage());
       }
    }

    public void blockAccount()
    {
        String accNo=InputUtil.getString("Enter Account Number: ");

       try
       {
           accountService.blockAccount(accNo);
           System.out.println("Account Blocked Successfully!");
       }catch (RuntimeException e)
       {
           System.out.println(e.getMessage());
       }
    }

    public void unblock()
    {
        String accNo=InputUtil.getString("Enter Account Number: ");

       try
       {
           accountService.unBlockAccount(accNo);
           System.out.println("Account Unblocked Successfully!");
       }catch (RuntimeException e)
       {
           System.out.println(e.getMessage());
       }
    }

    public void getAccountHistory()
    {
        String accNo=InputUtil.getString("Enter Account Number: ");

       try
       {
           List<Transaction> transactions=accountService.getAccountHistory(accNo);

           if(transactions.isEmpty())
           {
               System.out.println("No Transactions Found For This Account");
           }else {
               System.out.println("Account History: " );
               transactions.forEach(System.out::println);
           }
       }catch(Exception e)
       {
           System.out.println(e.getMessage());
       }
    }
}
