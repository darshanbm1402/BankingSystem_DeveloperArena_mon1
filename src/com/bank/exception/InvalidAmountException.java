package com.bank.exception;

public class InvalidAmountException extends BankingException {

    public InvalidAmountException(double amount) {
        super("Invalid transaction amount: ₹" + amount +
              ". Amount must be greater than zero.");
    }
}
