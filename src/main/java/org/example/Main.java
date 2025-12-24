package org.example;

import org.example.controller.ATMController;
import org.example.controller.AccountController;
import org.example.controller.TransactionController;
import org.example.repository.ATMRepository;
import org.example.repository.AccountRepository;
import org.example.repository.TransactionRepository;
import org.example.services.ATMService;
import org.example.services.AccountService;
import org.example.services.AuthService;
import org.example.services.TransactionService;
import org.example.util.InputUtil;


public class Main {


    public static void main(String[] args) {
        ATMRepository atmRepository = new ATMRepository();
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        ATMService atmService = new ATMService(atmRepository);
        AccountService accountService = new AccountService(accountRepository, transactionRepository);
        TransactionService transactionService = new TransactionService(accountRepository, transactionRepository, atmService);
        AuthService authService = new AuthService(accountRepository);

        ATMController atmController = new ATMController(atmService, authService, accountService);
        AccountController accountController = new AccountController(accountService);
        TransactionController transactionController = new TransactionController(transactionService);

        while (true) {
            System.out.println("===== Welcome To ATM Simulator ====== ");
            System.out.println("1)Account Menu");
            System.out.println("2)ATM Menu");
            System.out.println("3)Transaction Menu");
            System.out.println("4) Exit");

            int choice = InputUtil.getInt("Enter Your Choice: ");

            switch (choice) {
                case 1: accountMenu(accountController); break;
                case 2:ATMMenu(atmController); break;
                case 3:TransactionMenu(transactionController); break;
                case 4:System.exit(0); break;
                default:
                    System.out.println("Invalid Choice Choose 1-4:");
            }
        }
    }

    public static void accountMenu(AccountController accountController) {
        while (true) {
            System.out.println("====== Account Menu ======");
            System.out.println("1)Create Account");
            System.out.println("2)Delete Account");
            System.out.println("3)Update Account");
            System.out.println("4)Get Account Details");
            System.out.println("5)Get Account Balance");
            System.out.println("6)Block Account");
            System.out.println("7)UnBlock Account");
            System.out.println("8)Get Account Transaction History");
            System.out.println("9) <- Back");

            int choice = InputUtil.getInt("Enter Your Choice: ");

            switch (choice) {
                case 1:
                    accountController.createAccount();
                    break;
                case 2:
                    accountController.deleteAccount();
                    break;
                case 3:
                    accountController.updateAccount();
                    break;
                case 4:
                    accountController.getAccountDetails();
                    break;
                case 5:
                    accountController.getAccountBalance();
                    break;
                case 6:
                    accountController.blockAccount();
                    break;
                case 7:
                    accountController.unblock();
                    break;
                case 8:
                    accountController.getAccountHistory();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid Option Choose 1-9: ");
            }
        }
    }

    public static void ATMMenu(ATMController atmController) {
        while (true) {
            System.out.println("===== ATM Menu ======");
            System.out.println("1)Add ATM Details");
            System.out.println("2)Authenticate Account");
            System.out.println("3)Get ATM Details");
            System.out.println("4)Check ATM Status");
            System.out.println("5)Check ATM Cash Availability");
            System.out.println("6)Deduct ATM Cash");
            System.out.println("7)Refill ATM Cash");
            System.out.println("8)<- Back");

            int choice = InputUtil.getInt("Enter Your Choice:");

            switch (choice) {
                case 1:
                    atmController.addATM();
                    break;
                case 2:
                    atmController.authentication();
                    break;
                case 3:
                    atmController.getATMDetails();
                    break;
                case 4:
                    atmController.checkAtmStatus();
                    break;
                case 5:
                    atmController.checkATMCashAvailability();
                    break;
                case 6:
                    atmController.deductATMCash();
                    break;
                case 7:
                    atmController.refillATMCash();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Invalid Option Choose 1-6: ");
            }
        }
    }

    public static void TransactionMenu(TransactionController transactionController) {
        while (true) {
            System.out.println("===== Transaction Menu =====");
            System.out.println("1)Withdraw Cash");
            System.out.println("2)Deposit Cash");
            System.out.println("3)Balance Enquiry");
            System.out.println("4)<- Back");

            int choice = InputUtil.getInt("Enter Your Choice: ");

            switch (choice) {
                case 1:
                    transactionController.withDrawCash();
                    break;
                case 2:
                    transactionController.depositCash();
                    break;
                case 3:
                    transactionController.balanceEnquiry();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid Choice Choose 1-4:");
            }
        }
    }
}
