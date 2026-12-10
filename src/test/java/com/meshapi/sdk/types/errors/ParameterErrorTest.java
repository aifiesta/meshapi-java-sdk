package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ParameterErrorTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsTypedFieldsAndKeepsUnknownOnes() throws Exception {
        ParameterError e = mapper.readValue(
            "{\"param\":\"reasoning_effort\",\"reason\":\"value_not_supported\",\"hint\":\"x\"}",
            ParameterError.class);
        assertEquals("reasoning_effort", e.param);
        assertEquals("value_not_supported", e.reason);
        assertEquals("x", e.getExtra().get("hint"));
    }

    @Test
    void toleratesEmptyBody() throws Exception {
        ParameterError e = mapper.readValue("{}", ParameterError.class);
        assertNull(e.param);
        assertNull(e.reason);
    }
}
