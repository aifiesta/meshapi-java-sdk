package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesParameterError() throws Exception {
        String json = "{\"message\":\"bad\",\"code\":\"invalid_request\","
                + "\"parameter_error\":{\"param\":\"reasoning_effort\"}}";
        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);
        assertEquals("bad", detail.message);
        assertTrue(detail.hasParameterError());
        assertEquals("reasoning_effort", detail.parameterError.get("param").asText());
    }

    @Test
    void parameterErrorIsAbsentWhenNotSent() throws Exception {
        ErrorDetail detail = mapper.readValue("{\"message\":\"bad\"}", ErrorDetail.class);
        assertFalse(detail.hasParameterError());
    }

    @Test
    void nullParameterErrorIsTreatedAsAbsent() throws Exception {
        ErrorDetail detail = mapper.readValue("{\"parameter_error\":null}", ErrorDetail.class);
        assertFalse(detail.hasParameterError());
    }
}
