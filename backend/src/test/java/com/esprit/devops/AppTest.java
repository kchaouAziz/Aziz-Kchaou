package com.esprit.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Unit test for simple App.
 */
class AppTest {

    @Test
    void shouldRunMainWithoutException() {
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}
