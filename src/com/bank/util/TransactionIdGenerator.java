package com.bank.util;

import java.util.concurrent.atomic.AtomicLong;

public class TransactionIdGenerator {

    private static final AtomicLong COUNTER = new AtomicLong(0);

    private TransactionIdGenerator() {}

    public static String generate() {
        return "TXN-" + COUNTER.incrementAndGet();
    }
}
