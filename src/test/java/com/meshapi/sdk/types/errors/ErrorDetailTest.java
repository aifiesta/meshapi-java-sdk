package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void parsesParameterErrorWithActions() throws Exception {
        String json = "{\"message\":\"bad\",\"code\":\"unprocessable_entity\",\"param\":\"top_p\","
                + "\"parameter_error\":{\"parameter\":\"top_p\",\"reason\":\"parameter_not_supported\","
                + "\"decided_by\":\"provider\",\"confidence\":\"inferred\",\"actions\":["
                + "{\"type\":\"remove_parameter\",\"parameter\":\"top_p\"},"
                + "{\"type\":\"use_provider\",\"provider\":\"anthropic\"}]}}";
        ErrorDetail d = mapper.readValue(json, ErrorDetail.class);
        assertEquals("top_p", d.param);
        assertNotNull(d.parameterError);
        assertEquals("parameter_not_supported", d.parameterError.reason);
        assertEquals("provider", d.parameterError.decidedBy);
        assertEquals("inferred", d.parameterError.confidence);
        assertEquals(2, d.parameterError.actions.size());
        assertTrue(d.parameterError.actions.get(0).isRemoveParameter());
        assertEquals("top_p", d.parameterError.actions.get(0).parameter);
        assertTrue(d.parameterError.actions.get(1).isUseProvider());
        assertEquals("anthropic", d.parameterError.actions.get(1).provider);
    }

    @Test
    void parameterErrorIsOptional() throws Exception {
        ErrorDetail d = mapper.readValue("{\"message\":\"x\",\"extra\":1}", ErrorDetail.class);
        assertNull(d.parameterError);
    }
}
