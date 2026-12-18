package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KeyIntrospectionTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void parsesExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"expires_at\":\"2027-01-01T00:00:00Z\"}", KeyIntrospection.class);
        assertEquals("2027-01-01T00:00:00Z", k.expiresAt);
        assertTrue(k.hasExpiry());
    }

    @Test
    void nullExpiresAtMeansNeverExpires() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"expires_at\":null,\"other\":1}", KeyIntrospection.class);
        assertNull(k.expiresAt);
        assertFalse(k.hasExpiry());
    }
}
