package com.example.flakydemo.support;

import java.time.Duration;
import java.time.Instant;
import java.util.function.BooleanSupplier;

/**
 * Tiny polling helper to avoid Thread.sleep() in stable tests.
 */
public final class Eventually {
    private Eventually() {}

    public static void assertWithin(Duration timeout, Duration pollEvery, BooleanSupplier condition) {
        Instant end = Instant.now().plus(timeout);
        while (Instant.now().isBefore(end)) {
            if (condition.getAsBoolean()) {
                return;
            }
            try {
                Thread.sleep(Math.max(1, pollEvery.toMillis()));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new AssertionError("Interrupted while waiting");
            }
        }
        throw new AssertionError("Condition not met within " + timeout);
    }
}
