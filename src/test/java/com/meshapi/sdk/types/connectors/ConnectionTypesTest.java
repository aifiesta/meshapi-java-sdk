package com.meshapi.sdk.types.connectors;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class ConnectionTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void connectionCreatedReadsNameAndLabel() throws Exception {
        String body = "{\"id\":\"c1\",\"toolkit\":\"gmail\",\"status\":\"initiated\","
                + "\"name\":\"support\",\"label\":\"gmail-support\",\"extra\":1}";
        ConnectionCreated c = mapper.readValue(body, ConnectionCreated.class);
        assertEquals("support", c.name);
        assertEquals("gmail-support", c.label);
    }

    @Test
    void connectionOutReadsNameAndLabel() throws Exception {
        String body = "{\"id\":\"c1\",\"status\":\"active\",\"name\":\"support\",\"label\":\"gmail-support\"}";
        ConnectionOut c = mapper.readValue(body, ConnectionOut.class);
        assertEquals("support", c.name);
        assertEquals("gmail-support", c.label);
    }

    @Test
    void nameAndLabelAreOptional() throws Exception {
        ConnectionOut c = mapper.readValue("{\"id\":\"c1\"}", ConnectionOut.class);
        assertNull(c.name);
        assertNull(c.label);
    }
}
