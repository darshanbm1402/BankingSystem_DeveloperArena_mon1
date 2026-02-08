package com.bank.util;

import com.bank.exception.InvalidAmountException;

public class ValidationUtil {

    private ValidationUtil() {}

    public static void validateAmount(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
    }

    public static void validateString(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }
}
