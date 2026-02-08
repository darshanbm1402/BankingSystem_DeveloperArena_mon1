package com.bank.exception;

public class TransactionFailedException extends BankingException {

    public TransactionFailedException(String reason) {
        super("Transaction failed: " + reason);
    }
}
