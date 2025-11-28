package com.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final String accountType; // "SAVINGS" or "CHECKING"
    private final List<String> transactionHistory = new ArrayList<>();

    // Constructor with full validation
    public BankAccount(String accountNumber, String accountHolder, double initialBalance, String accountType) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        if (!accountType.equalsIgnoreCase("SAVINGS") && !accountType.equalsIgnoreCase("CHECKING")) {
            throw new IllegalArgumentException("Account type must be SAVINGS or CHECKING");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.accountType = accountType.toUpperCase();
        addTransaction("Account created with initial balance: " + initialBalance);
    }

    // Deposit with validation and message
    public String deposit(double amount) {
        if (amount <= 0) {
            return "Failed: Deposit amount must be positive";
        }
        balance += amount;
        addTransaction("Deposit: +" + amount);
        return "Success: Deposited " + amount + ". New balance: " + balance;
    }

    // Withdraw with strict balance check (no overdraft unless CHECKING)
    public String withdraw(double amount) {
        if (amount <= 0) {
            return "Failed: Withdrawal amount must be positive";
        }
        double maxAllowed = balance + (accountType.equals("CHECKING") ? 500000 : 0);
        if (amount > maxAllowed) {
            return "Failed: Insufficient funds. Available: " + balance + 
                   (accountType.equals("CHECKING") ? " (Overdraft up to 500,000 allowed)" : "");
        }
        balance -= amount;
        addTransaction("Withdrawal: -" + amount);
        return "Success: Withdrew " + amount + ". New balance: " + balance;
    }

    // Transfer with validation
    public String transfer(BankAccount targetAccount, double amount) {
        if (amount <= 0) {
            return "Failed: Transfer amount must be positive";
        }
        if (amount > balance) {
            return "Failed: Insufficient funds for transfer";
        }
        if (targetAccount == null) {
            return "Failed: Target account cannot be null";
        }

        this.balance -= amount;
        targetAccount.balance += amount;

        addTransaction("Transfer OUT to " + targetAccount.getAccountNumber() + ": -" + amount);
        targetAccount.addTransaction("Transfer IN from " + this.accountNumber + ": +" + amount);

        return "Success: Transferred " + amount + " to account " + targetAccount.getAccountNumber();
    }

    // Getters
    public String getAccountInfo() {
        return "Account: " + accountNumber +
               " | Holder: " + accountHolder +
               " | Type: " + accountType +
               " | Balance: " + balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    // Private helper for history
    private void addTransaction(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        transactionHistory.add("[" + timestamp + "] " + message);
    }

    @Override
    public String toString() {
        return getAccountInfo();
    }
}