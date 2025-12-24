package org.example.controller;

import org.example.model.ATM;
import org.example.services.ATMService;
import org.example.services.AccountService;
import org.example.services.AuthService;
import org.example.util.InputUtil;

import java.math.BigDecimal;

public class ATMController {
    private final ATMService atmService;
    private final AccountService accountService;
    private final AuthService authService;

    public ATMController(ATMService atmService, AuthService authService, AccountService accountService) {
        this.atmService = atmService;
        this.authService = authService;
        this.accountService = accountService;
    }


    public void authentication() {
        String accNo = InputUtil.getString("Enter Account Number: ");
        long pin = InputUtil.getLong("Enter Pin: ");

        try {
            boolean authorized = authService.authenticate(accNo, pin);
            if (authorized) {
                System.out.println("Authentication Successful");
                accountService.getAccountDetails(accNo);
            } else {
                System.out.println("Incorrect Account Number or Pin");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void addATM()
    {
        String atmId=InputUtil.getString("Enter ATM Id:");
        String location=InputUtil.getString("Enter Location: ");
        boolean isActive=InputUtil.getBoolean("Is ATM Active: ");
        BigDecimal availableCash=InputUtil.getBigDecimal("Enter Available Cash: ");

        atmService.addATM(new ATM(atmId,location,isActive,availableCash));
    }

    public void getATMDetails()
    {
        String atmId=InputUtil.getString("Enter ATM Id: ");

        try
        {
            ATM atm=atmService.getATM(atmId);
            if(atm!=null)
            {
                System.out.println(atm);
            }else {
                System.out.println("No Record Found With The Atm Id: "+atmId);
            }
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void checkAtmStatus()
    {
        String atmId=InputUtil.getString("Enter ATM Id: ");

        try
        {
            boolean isActive=atmService.validateAtmActive(atmId);
            if(isActive)
            {
                System.out.println("ATM Is Active");
            }else {
                System.out.println("ATM Is Not Active");
            }
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void checkATMCashAvailability()
    {
        String atmId=InputUtil.getString("Enter Atm Id: ");
        BigDecimal amount=InputUtil.getBigDecimal("Enter Amount: ");

        try
        {
           boolean isSufficient= atmService.validateSufficientCash(atmId,amount);
           if(isSufficient)
               System.out.println("Cash Available");
           else
               System.out.println("Cash Not Available");
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void deductATMCash()
    {
        String atmId=InputUtil.getString("Enter Atm Id: ");
        BigDecimal amount=InputUtil.getBigDecimal("Enter Amount: ");

        try{
            atmService.deductCash(atmId,amount);
            System.out.println("Amount Deducted "+amount);
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public void refillATMCash()
    {
        String atmId=InputUtil.getString("Enter Atm Id: ");
        BigDecimal amount=InputUtil.getBigDecimal("Enter Amount: ");

        try
        {
            atmService.refillCash(atmId,amount);
        }catch (Exception e)
        {
            System.out.println(e.getMessage());
        }

    }




}
