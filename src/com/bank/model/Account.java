package com.bank.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    protected String accountNumber;
    protected String holderName;
    protected AccountType accountType;
    protected double balance;
    protected List<Transaction> transactions;

    protected Account(String accountNumber, String holderName, AccountType accountType) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = 0.0;               // IMPORTANT: start from ₹0
        this.transactions = new ArrayList<>();
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    // Common behavior
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void credit(double amount) {
        balance += amount;
    }

    public void debit(double amount) {
        balance -= amount;
    }

    // Each account calculates interest differently
    public abstract double calculateInterest(int days);
}
