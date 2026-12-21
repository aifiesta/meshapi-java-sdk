package com.meshapi.sdk.types.connectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class ConnectionTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void connectionCreatedReadsLabelAndName() throws Exception {
        String body = """
                {"label":"gmail-support","name":"support","extra":1}
                """;
        ConnectionCreated c = mapper.readValue(body, ConnectionCreated.class);
        assertEquals("gmail-support", c.label);
        assertEquals("support", c.name);
    }

    @Test
    void connectionOutReadsLabelAndName() throws Exception {
        String body = """
                {"label":"gmail-company","name":null}
                """;
        ConnectionOut c = mapper.readValue(body, ConnectionOut.class);
        assertEquals("gmail-company", c.label);
        assertNull(c.name);
    }
}
