package com.bank.model;

public class FixedDepositAccount extends Account {

    private static final double INTEREST_RATE = 0.065; // 6.5%

    public FixedDepositAccount(String accountNumber, String holderName) {
        super(accountNumber, holderName, AccountType.FIXED_DEPOSIT);
    }

    @Override
    public double calculateInterest(int days) {
        if (balance <= 0 || days <= 0) {
            return 0;
        }
        return balance * INTEREST_RATE * days / 365;
    }
}
