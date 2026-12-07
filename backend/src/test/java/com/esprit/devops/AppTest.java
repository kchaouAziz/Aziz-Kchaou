package com.esprit.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for App.
 */
class AppTest {

    @Test
    void shouldRunMainWithoutException() {
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }

    @Test
    void shouldReturnDefaultGreetingWhenArgsEmptyOrInvalid() {
        assertEquals("Hello World!", App.buildGreeting(new String[]{}));
        assertEquals("Hello World!", App.buildGreeting(null));
        assertEquals("Hello World!", App.buildGreeting(new String[]{null}));
        assertEquals("Hello World!", App.buildGreeting(new String[]{"   "}));
    }

    @Test
    void shouldReturnCustomGreetingWhenNameProvided() {
        assertEquals("Hello, Aziz!", App.buildGreeting(new String[]{"  Aziz  "}));
    }
}
