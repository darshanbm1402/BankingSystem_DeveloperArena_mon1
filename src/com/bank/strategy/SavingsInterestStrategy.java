package com.bank.strategy;

public class SavingsInterestStrategy implements InterestStrategy {

    private static final double INTEREST_RATE = 0.04; // 4%

    @Override
    public double calculateInterest(double balance) {
        return balance * INTEREST_RATE;
    }
}
