package com.meshapi.sdk.types;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.errors.ErrorDetail;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailParameterErrorTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsParameterError() throws Exception {
        String json = "{\"message\":\"bad\",\"code\":\"invalid_request\",\"parameter_error\":{\"param\":\"top_p\"}}";
        ErrorDetail d = mapper.readValue(json, ErrorDetail.class);
        assertTrue(d.hasParameterError());
        assertEquals("top_p", d.parameterError.get("param"));
    }

    @Test
    void parameterErrorAbsentIsNull() throws Exception {
        ErrorDetail d = mapper.readValue("{\"message\":\"bad\"}", ErrorDetail.class);
        assertFalse(d.hasParameterError());
    }
}
