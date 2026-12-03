package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParameterErrorTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsParameterErrorWithActions() throws Exception {
        String json = "{\"code\":\"unprocessable_entity\",\"message\":\"bad\",\"param\":\"top_p\","
                + "\"parameter_error\":{\"parameter\":\"top_p\",\"reason\":\"parameter_not_supported\","
                + "\"decided_by\":\"provider\",\"confidence\":\"inferred\",\"actions\":["
                + "{\"type\":\"remove_parameter\",\"parameter\":\"top_p\"},"
                + "{\"type\":\"use_provider\",\"provider\":\"anthropic\"}]}}";
        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);
        assertEquals("top_p", detail.param);
        ParameterError pe = detail.parameterError;
        assertNotNull(pe);
        assertEquals("top_p", pe.parameter);
        assertEquals(ParameterError.REASON_PARAMETER_NOT_SUPPORTED, pe.reason);
        assertEquals("provider", pe.decidedBy);
        assertEquals("inferred", pe.confidence);
        assertEquals(2, pe.actions.size());
        assertTrue(pe.actions.get(0).isRemoveParameter());
        assertEquals("top_p", pe.actions.get(0).parameter);
        assertTrue(pe.actions.get(1).isUseProvider());
        assertEquals("anthropic", pe.actions.get(1).provider);
    }

    @Test
    void parameterErrorIsOptional() throws Exception {
        ErrorDetail detail = mapper.readValue(
                "{\"code\":\"invalid_api_key\",\"message\":\"no\"}", ErrorDetail.class);
        assertNull(detail.parameterError);
    }
}
