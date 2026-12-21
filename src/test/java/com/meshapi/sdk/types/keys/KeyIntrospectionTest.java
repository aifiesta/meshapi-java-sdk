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
    void readsExpiresAt() throws Exception {
        KeyIntrospection k = mapper.readValue(
                "{\"expires_at\":\"2027-01-01T00:00:00Z\"}", KeyIntrospection.class);
        assertEquals(OffsetDateTime.parse("2027-01-01T00:00:00Z").toInstant(), k.expiresAt.toInstant());
    }

    @Test
    void nullExpiresAtMeansNeverExpires() throws Exception {
        KeyIntrospection k = mapper.readValue("{\"expires_at\":null}", KeyIntrospection.class);
        assertNull(k.expiresAt);
    }
}
