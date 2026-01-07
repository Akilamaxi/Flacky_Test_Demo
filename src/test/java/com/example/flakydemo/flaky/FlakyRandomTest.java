package com.example.flakydemo.flaky;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Intentionally flaky: uses randomness without a fixed seed.
 * About ~5% chance to fail.
 */
@Tag("flaky")
class FlakyRandomTest {

    @Test
    void random_shouldUsuallyBeHigh() {
        int n = ThreadLocalRandom.current().nextInt(0, 100);
        // Fails when n < 5
        assertThat(n).isGreaterThanOrEqualTo(5);
    }
}
