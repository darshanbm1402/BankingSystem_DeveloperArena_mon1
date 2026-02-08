package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;

import java.util.HashMap;
import java.util.Map;

public class BankingService {

    // Stores all accounts by account number
    private final Map<String, Account> accountStore = new HashMap<>();

    /* ---------------- ACCOUNT OPERATIONS ---------------- */

    public void addAccount(Account account) {
        accountStore.put(account.getAccountNumber(), account);
    }

    public Account getAccount(String accountNumber) {
        Account account = accountStore.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException(accountNumber);
        }
        return account;
    }

    public void displayAllAccounts() {
        if (accountStore.isEmpty()) {
            System.out.println("⚠️ No accounts found");
            return;
        }

        System.out.println("\n--- All Accounts ---");
        for (Account account : accountStore.values()) {
            System.out.println(
                    "Account No: " + account.getAccountNumber() +
                    " | Name: " + account.getHolderName() +
                    " | Type: " + account.getAccountType() +
                    " | Balance: ₹" + account.getBalance()
            );
        }
    }

    /* ---------------- TRANSACTION OPERATIONS ---------------- */

    public void deposit(String accountNumber, double amount) {
        validateAmount(amount);

        Account account = getAccount(accountNumber);
        account.credit(amount);

        account.addTransaction(
                new Transaction(
                        TransactionType.DEPOSIT,
                        amount,
                        "Deposit to account"
                )
        );
    }

    public void withdraw(String accountNumber, double amount) {
        validateAmount(amount);

        Account account = getAccount(accountNumber);

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    account.getBalance(),
                    amount
            );
        }

        account.debit(amount);

        account.addTransaction(
                new Transaction(
                        TransactionType.WITHDRAW,
                        amount,
                        "Withdrawal from account"
                )
        );
    }

    public void transfer(String fromAccountNo, String toAccountNo, double amount) {
        validateAmount(amount);

        Account from = getAccount(fromAccountNo);
        Account to = getAccount(toAccountNo);

        if (from.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    from.getBalance(),
                    amount
            );
        }

        from.debit(amount);
        to.credit(amount);

        from.addTransaction(
                new Transaction(
                        TransactionType.TRANSFER,
                        amount,
                        "Transferred to " + toAccountNo
                )
        );

        to.addTransaction(
                new Transaction(
                        TransactionType.TRANSFER,
                        amount,
                        "Received from " + fromAccountNo
                )
        );
    }

    /* ---------------- VALIDATION ---------------- */

    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
    }
}
