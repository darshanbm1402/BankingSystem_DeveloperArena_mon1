package com.bank.model;

public class Loan {

    private String loanId;
    private String accountNumber;
    private double principal;
    private double interestRate;
    private int tenureMonths;

    public Loan(String loanId, String accountNumber,
                double principal, double interestRate, int tenureMonths) {
        this.loanId = loanId;
        this.accountNumber = accountNumber;
        this.principal = principal;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
    }

    public double calculateEMI() {
        double monthlyRate = interestRate / 12 / 100;
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths))
                / (Math.pow(1 + monthlyRate, tenureMonths) - 1);
    }

    public String getLoanId() {
        return loanId;
    }
}
