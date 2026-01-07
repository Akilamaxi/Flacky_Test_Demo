package com.example.flakydemo;

import com.example.flakydemo.support.Eventually;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.assertj.core.api.Assertions.assertThat;

class StableEventuallyTest {

    @Test
    void eventually_becomesTrue() {
        AtomicBoolean flag = new AtomicBoolean(false);

        new Thread(() -> {
            try {
                Thread.sleep(30);
            } catch (InterruptedException ignored) {}
            flag.set(true);
        }).start();

        Eventually.assertWithin(Duration.ofMillis(500), Duration.ofMillis(10), flag::get);
        assertThat(flag.get()).isTrue();
    }
}
