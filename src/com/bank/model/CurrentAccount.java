package com.bank.model;

public class CurrentAccount extends Account {

    private static final double INTEREST_RATE = 0.005; // 0.5%

    public CurrentAccount(String accountNumber, String holderName) {
        super(accountNumber, holderName, AccountType.CURRENT);
    }

    @Override
    public double calculateInterest(int days) {
        if (balance <= 0 || days <= 0) {
            return 0;
        }
        return balance * INTEREST_RATE * days / 365;
    }
}
