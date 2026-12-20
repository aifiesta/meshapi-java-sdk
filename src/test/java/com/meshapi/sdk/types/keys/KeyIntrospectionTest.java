package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KeyIntrospectionTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue(
                "{\"id\":\"k1\",\"expires_at\":\"2027-01-01T00:00:00Z\"}", KeyIntrospection.class);
        assertEquals("2027-01-01T00:00:00Z", k.expiresAt);
    }

    @Test
    void nullExpiresAtMeansNoExpiry() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"id\":\"k1\",\"expires_at\":null}", KeyIntrospection.class);
        assertNull(k.expiresAt);
    }
}
