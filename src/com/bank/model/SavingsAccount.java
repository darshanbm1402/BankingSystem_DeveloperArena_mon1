package com.bank.model;

public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.04; // 4%

    public SavingsAccount(String accountNumber, String holderName) {
        super(accountNumber, holderName, AccountType.SAVINGS);
    }

    @Override
    public double calculateInterest(int days) {
        if (balance <= 0 || days <= 0) {
            return 0;
        }
        return balance * INTEREST_RATE * days / 365;
    }
}
