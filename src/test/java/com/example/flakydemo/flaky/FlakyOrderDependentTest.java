package com.example.flakydemo.flaky;

import com.example.flakydemo.support.SharedCounter;
import org.junit.jupiter.api.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Intentionally flaky: relies on shared mutable static state that may not be reset.
 * Depending on test order or retries, this can fail.
 */
@Tag("flaky")
@TestMethodOrder(MethodOrderer.Random.class)
class FlakyOrderDependentTest {

    @BeforeEach
    void maybeReset() {
        if (System.nanoTime() % 2 == 0) {
            SharedCounter.reset();
        }
    }

    @Test
    void counter_shouldBeOneAfterFirstIncrement() {
        int val = SharedCounter.incrementAndGet();
        assertThat(val).isEqualTo(1);
    }

    @Test
    void counter_shouldBeTwoAfterSecondIncrement() {
        int val = SharedCounter.incrementAndGet();
        assertThat(val).isEqualTo(2);
    }
}
