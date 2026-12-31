package com.meshapi.sdk.types.keys;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class KeyIntrospectionTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsExpiresAt() throws Exception {
        String body = """
                {"expires_at":"2027-01-01T00:00:00Z"}
                """;
        KeyIntrospection k = mapper.readValue(body, KeyIntrospection.class);
        assertEquals("2027-01-01T00:00:00Z", k.expiresAt);
    }

    @Test
    void nullExpiresAtMeansNeverExpires() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"expires_at\":null}", KeyIntrospection.class);
        assertNull(k.expiresAt);
    }
}
