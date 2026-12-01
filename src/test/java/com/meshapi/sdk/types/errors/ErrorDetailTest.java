package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsParameterErrorBlock() throws Exception {
        String json = "{\"message\":\"bad\",\"type\":\"invalid_request_error\",\"param\":\"logprobs\","
                + "\"parameter_error\":{\"parameter\":\"logprobs\",\"reason\":\"parameter_not_supported\","
                + "\"decided_by\":\"provider\",\"confidence\":\"inferred\",\"action\":{\"type\":\"remove_parameter\"}}}";
        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);
        assertEquals("logprobs", detail.param);
        assertTrue(detail.hasParameterError());
        ParameterError pe = detail.parameterError;
        assertEquals("logprobs", pe.parameter);
        assertTrue(pe.isParameterNotSupported());
        assertFalse(pe.isValueNotSupported());
        assertEquals("provider", pe.decidedBy);
        assertEquals("inferred", pe.confidence);
        assertNotNull(pe.action);
    }

    @Test
    void readsValueNotSupported() throws Exception {
        String json = "{\"parameter_error\":{\"parameter\":\"max_output_tokens\",\"reason\":\"value_not_supported\"}}";
        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);
        assertTrue(detail.parameterError.isValueNotSupported());
        assertNull(detail.parameterError.action);
    }

    @Test
    void parameterErrorIsOptional() throws Exception {
        ErrorDetail detail = mapper.readValue("{\"message\":\"bad\",\"code\":\"x\",\"unknown\":true}", ErrorDetail.class);
        assertFalse(detail.hasParameterError());
        assertNull(detail.parameterError);
        assertNull(detail.param);
    }
}
