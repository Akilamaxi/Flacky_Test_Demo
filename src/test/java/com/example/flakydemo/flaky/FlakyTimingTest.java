package com.example.flakydemo.flaky;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Intentionally flaky: asserts a very tight timing bound.
 * Can fail under CPU load / VM jitter.
 */
@Tag("flaky")
class FlakyTimingTest {

    @Test
    void operation_shouldFinishVeryFast() {
        Instant start = Instant.now();

        long sum = 0;
        for (int i = 0; i < 250_000; i++) {
            sum += i;
        }

        Duration elapsed = Duration.between(start, Instant.now());
        assertThat(elapsed.toMillis()).isLessThan(5);
        assertThat(sum).isGreaterThan(0);
    }
}
