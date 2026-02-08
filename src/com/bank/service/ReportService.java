package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Transaction;

import java.util.List;

public class ReportService {

    public double getTotalBalance(List<Account> accounts) {
        return accounts.stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public long getTransactionCount(List<Transaction> transactions) {
        return transactions.size();
    }

    public double getTotalDeposits(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getType().name().equals("DEPOSIT"))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
}
