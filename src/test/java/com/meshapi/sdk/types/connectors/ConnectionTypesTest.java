package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ConnectionTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void connectionCreatedReadsLabelAndName() throws Exception {
        ConnectionCreated c = mapper.readValue(
                "{\"label\":\"gmail-support\",\"name\":\"support\",\"extra\":1}",
                ConnectionCreated.class);
        assertEquals("gmail-support", c.label);
        assertEquals("support", c.name);
    }

    @Test
    void connectionOutReadsLabelAndName() throws Exception {
        ConnectionOut c = mapper.readValue(
                "{\"label\":\"gmail-support\",\"name\":\"support\"}",
                ConnectionOut.class);
        assertEquals("gmail-support", c.label);
        assertEquals("support", c.name);
    }

    @Test
    void missingFieldsAreNull() throws Exception {
        ConnectionOut c = mapper.readValue("{}", ConnectionOut.class);
        assertNull(c.label);
        assertNull(c.name);
    }
}
