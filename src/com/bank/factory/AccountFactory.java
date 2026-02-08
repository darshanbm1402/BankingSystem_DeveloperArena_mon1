package com.bank.factory;

import com.bank.model.*;

public class AccountFactory {

    private AccountFactory() {
        // prevent object creation
    }

    public static Account createAccount(
            AccountType accountType,
            String accountNumber,
            String holderName
    ) {

        return switch (accountType) {
            case SAVINGS ->
                    new SavingsAccount(accountNumber, holderName);

            case CURRENT ->
                    new CurrentAccount(accountNumber, holderName);

            case FIXED_DEPOSIT ->
                    new FixedDepositAccount(accountNumber, holderName);
        };
    }
}
