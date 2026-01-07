package com.example.flakydemo;

import com.example.flakydemo.web.GreetingController;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StableGreetingControllerTest {

    private final GreetingController controller = new GreetingController();

    @Test
    void greet_defaultsToWorld() {
        assertThat(controller.greet("World")).isEqualTo("Hello, World!");
    }

    @Test
    void greet_customName() {
        assertThat(controller.greet("Akila")).isEqualTo("Hello, Akila!");
    }
}
