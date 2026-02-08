package com.bank.util;

import java.util.concurrent.atomic.AtomicInteger;

public class AccountNumberGenerator {

    private static final AtomicInteger COUNTER = new AtomicInteger(1000);

    private AccountNumberGenerator() {}

    public static String generate() {
        return "ACC-" + COUNTER.incrementAndGet();
    }
}
