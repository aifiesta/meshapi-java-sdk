package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConnectionTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void connectionCreatedReadsNameAndLabel() throws Exception {
        String body = "{\"id\":\"c1\",\"toolkit\":\"gmail\",\"name\":\"support\",\"label\":\"gmail-support\",\"extra\":1}";
        ConnectionCreated c = mapper.readValue(body, ConnectionCreated.class);
        assertEquals("c1", c.id);
        assertEquals("support", c.name);
        assertEquals("gmail-support", c.label);
    }

    @Test
    void connectionOutReadsNameAndLabel() throws Exception {
        String body = "{\"id\":\"c2\",\"toolkit\":\"gmail\",\"name\":null,\"label\":\"gmail-company\"}";
        ConnectionOut c = mapper.readValue(body, ConnectionOut.class);
        assertEquals("c2", c.id);
        assertNull(c.name);
        assertEquals("gmail-company", c.label);
    }

    @Test
    void missingFieldsStayNull() throws Exception {
        ConnectionOut c = mapper.readValue("{\"id\":\"c3\"}", ConnectionOut.class);
        assertNull(c.name);
        assertNull(c.label);
    }
}
