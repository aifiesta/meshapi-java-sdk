package com.meshapi.sdk.types.keys;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class KeyIntrospectionTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue(
                "{\"id\":\"k1\",\"expires_at\":\"2027-01-01T00:00:00Z\"}", KeyIntrospection.class);
        assertEquals("2027-01-01T00:00:00Z", k.expiresAt);
    }

    @Test
    void expiresAtNullWhenAbsent() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"id\":\"k1\"}", KeyIntrospection.class);
        assertNull(k.expiresAt);
    }
}
