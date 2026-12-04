package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ErrorDetailTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void parsesParameterErrorWithBothActionTypes() throws Exception {
        String json = "{\"message\":\"unsupported\",\"code\":\"unprocessable_entity\",\"param\":\"top_k\","
                + "\"parameter_error\":{\"parameter\":\"top_k\",\"reason\":\"parameter_not_supported\","
                + "\"decided_by\":\"provider\",\"confidence\":\"inferred\",\"actions\":["
                + "{\"type\":\"remove_parameter\",\"parameter\":\"top_k\"},"
                + "{\"type\":\"use_provider\",\"provider\":\"anthropic\"}]}}";

        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);

        assertEquals("top_k", detail.param);
        ParameterError pe = detail.parameterError;
        assertNotNull(pe);
        assertEquals("top_k", pe.parameter);
        assertEquals("parameter_not_supported", pe.reason);
        assertEquals("provider", pe.decidedBy);
        assertEquals("inferred", pe.confidence);
        assertEquals(2, pe.actions.size());
        assertTrue(pe.actions.get(0).isRemoveParameter());
        assertEquals("top_k", pe.actions.get(0).parameter);
        assertTrue(pe.actions.get(1).isUseProvider());
        assertEquals("anthropic", pe.actions.get(1).provider);
    }

    @Test
    void parameterErrorIsNullWhenAbsent() throws Exception {
        ErrorDetail detail = mapper.readValue("{\"message\":\"bad\"}", ErrorDetail.class);
        assertNull(detail.parameterError);
    }

    @Test
    void unknownActionTypeStillParses() throws Exception {
        String json = "{\"parameter_error\":{\"actions\":[{\"type\":\"something_new\",\"extra\":1}]}}";
        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);
        ParameterErrorAction action = detail.parameterError.actions.get(0);
        assertEquals("something_new", action.type);
        assertFalse(action.isRemoveParameter());
        assertFalse(action.isUseProvider());
    }
}
