package com.example.flakydemo.support;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Intentionally shared mutable state to demonstrate order-dependent flakiness.
 * (In real projects, avoid this.)
 */
public final class SharedCounter {
    private static final AtomicInteger COUNTER = new AtomicInteger(0);

    private SharedCounter() {}

    public static int incrementAndGet() {
        return COUNTER.incrementAndGet();
    }

    public static int get() {
        return COUNTER.get();
    }

    public static void reset() {
        COUNTER.set(0);
    }
}
