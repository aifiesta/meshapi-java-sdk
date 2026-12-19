package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class KeyIntrospectionTest {

    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Test
    void parsesExpiresAt() throws Exception {
        String body = "{\"id\":\"key_1\",\"expires_at\":\"2030-01-01T00:00:00Z\"}";

        KeyIntrospection key = mapper.readValue(body, KeyIntrospection.class);

        assertEquals("key_1", key.id);
        assertEquals(OffsetDateTime.parse("2030-01-01T00:00:00Z").toInstant(), key.expiresAt.toInstant());
    }

    @Test
    void nullExpiresAtMeansNeverExpires() throws Exception {
        KeyIntrospection key = mapper.readValue("{\"id\":\"key_1\",\"expires_at\":null}", KeyIntrospection.class);

        assertNull(key.expiresAt);
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        KeyIntrospection key = mapper.readValue("{\"id\":\"key_1\",\"extra\":1}", KeyIntrospection.class);

        assertNull(key.expiresAt);
    }
}
