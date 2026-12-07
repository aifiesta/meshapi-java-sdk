package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesParameterError() throws Exception {
        String json = "{\"code\":\"invalid_request\",\"message\":\"bad\",\"parameter_error\":{\"param\":\"top_p\"}}";
        ErrorDetail e = mapper.readValue(json, ErrorDetail.class);
        assertEquals("invalid_request", e.code);
        assertNotNull(e.parameterError);
        assertEquals("top_p", e.parameterError.get("param").asText());
    }

    @Test
    void parameterErrorIsNullWhenAbsent() throws Exception {
        ErrorDetail e = mapper.readValue("{\"code\":\"x\",\"message\":\"y\"}", ErrorDetail.class);
        assertNull(e.parameterError);
    }
}
