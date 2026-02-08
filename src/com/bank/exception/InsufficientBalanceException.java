package com.bank.exception;

public class InsufficientBalanceException extends BankingException {

    public InsufficientBalanceException(double balance, double amount) {
        super("Insufficient balance. Available: ₹" + balance +
              ", Requested: ₹" + amount);
    }
}
