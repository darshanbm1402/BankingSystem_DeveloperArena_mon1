package com.bank.strategy;

public class FDInterestStrategy implements InterestStrategy {

    private static final double INTEREST_RATE = 0.065; // 6.5%

    @Override
    public double calculateInterest(double balance) {
        return balance * INTEREST_RATE;
    }
}
