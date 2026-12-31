package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

class KeyIntrospectionTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserialisesExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue(
                "{\"id\":\"k1\",\"expires_at\":\"2030-01-01T00:00:00Z\",\"extra\":1}",
                KeyIntrospection.class);
        assertEquals("2030-01-01T00:00:00Z", k.expiresAt);
        assertEquals(OffsetDateTime.parse("2030-01-01T00:00:00Z"), k.expiresAtTime());
        assertFalse(k.isExpired(OffsetDateTime.parse("2029-12-31T23:59:59Z")));
        assertTrue(k.isExpired(OffsetDateTime.parse("2030-01-01T00:00:00Z")));
    }

    @Test
    void nullExpiresAtMeansNever() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"id\":\"k1\",\"expires_at\":null}", KeyIntrospection.class);
        assertNull(k.expiresAt);
        assertNull(k.expiresAtTime());
        assertFalse(k.isExpired(OffsetDateTime.now()));
    }
}
