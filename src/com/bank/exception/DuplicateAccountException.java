package com.bank.exception;

public class DuplicateAccountException extends BankingException {

    public DuplicateAccountException(String accountNumber) {
        super("Account already exists with number: " + accountNumber);
    }
}
