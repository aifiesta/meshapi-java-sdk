package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PathsTest {

    @Test
    void encodesReservedCharacters() {
        assertEquals("a%2Fb%20c", Paths.segment("id", "a/b c"));
    }

    @Test
    void rejectsBlank() {
        assertThrows(IllegalArgumentException.class, () -> Paths.segment("id", " "));
        assertThrows(IllegalArgumentException.class, () -> Paths.segment("id", null));
    }
}
