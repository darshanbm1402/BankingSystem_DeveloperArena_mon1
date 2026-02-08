package com.bank.strategy;

public class CurrentInterestStrategy implements InterestStrategy {

    private static final double INTEREST_RATE = 0.005; // 0.5%

    @Override
    public double calculateInterest(double balance) {
        return balance * INTEREST_RATE;
    }
}
