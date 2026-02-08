package com.bank.service;

import com.bank.exception.LoanNotAllowedException;
import com.bank.model.Loan;
import com.bank.model.Loan;

public class LoanService {

    public void approveLoan(Loan loan) {
        if (loan.getAmount() <= 0) {
            throw new LoanNotAllowedException("Invalid loan amount");
        }

        if (loan.getTenureYears() > 30) {
            throw new LoanNotAllowedException("Tenure exceeds maximum limit");
        }

        loan.setApproved(true);
    }

    public double calculateEMI(Loan loan) {
        double monthlyRate = loan.getInterestRate() / (12 * 100);
        int months = loan.getTenureYears() * 12;

        return (loan.getAmount() * monthlyRate * Math.pow(1 + monthlyRate, months)) /
               (Math.pow(1 + monthlyRate, months) - 1);
    }
}
