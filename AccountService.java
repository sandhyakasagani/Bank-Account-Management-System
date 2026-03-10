// src/AccountService.java

import java.util.ArrayList;

public class AccountService {

    private ArrayList<Account> accounts;

    public AccountService() {
        accounts = new ArrayList<>();
    }

    // Create new account
    public void createAccount(Account account) {
        accounts.add(account);
        System.out.println("Account created successfully!");
    }

    // Deposit money
    public void depositMoney(int accountNumber, double amount) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                acc.deposit(amount);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    // Withdraw money
    public void withdrawMoney(int accountNumber, double amount) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                acc.withdraw(amount);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    // Check balance
    public void checkBalance(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                acc.displayAccount();
                return;
            }
        }
        System.out.println("Account not found!");
    }

    // Display all accounts
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available!");
            return;
        }

        for (Account acc : accounts) {
            acc.displayAccount();
        }
    }
}