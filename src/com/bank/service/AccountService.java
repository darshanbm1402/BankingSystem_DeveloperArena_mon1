package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.DuplicateAccountException;
import com.bank.model.Account;

import java.util.HashMap;
import java.util.Map;

public class AccountService {

    private final Map<String, Account> accountStore = new HashMap<>();

    public void createAccount(Account account) {
        if (accountStore.containsKey(account.getAccountNumber())) {
            throw new DuplicateAccountException("Account already exists");
        }
        accountStore.put(account.getAccountNumber(), account);
    }

    public Account getAccount(String accountNumber) {
        Account account = accountStore.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account not found");
        }
        return account;
    }

    public void closeAccount(String accountNumber) {
        if (!accountStore.containsKey(accountNumber)) {
            throw new AccountNotFoundException("Account not found");
        }
        accountStore.remove(accountNumber);
    }

    public Map<String, Account> getAllAccounts() {
        return accountStore;
    }
}
