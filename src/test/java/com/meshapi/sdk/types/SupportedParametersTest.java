package com.meshapi.sdk.types;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.errors.ErrorDetail;
import com.meshapi.sdk.types.models.ModelOut;
import com.meshapi.sdk.types.models.ModelProviderOut;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupportedParametersTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void modelOutReadsSupportedParameters() throws Exception {
        String json = "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"top_p\"],\"extra\":1}";
        ModelOut model = mapper.readValue(json, ModelOut.class);
        assertEquals("openai/gpt-4o-mini", model.id);
        assertEquals(List.of("temperature", "top_p"), model.supportedParameters);
        assertTrue(model.supportsParameter("temperature"));
        assertFalse(model.supportsParameter("audio"));
    }

    @Test
    void modelOutNullSupportedParameters() throws Exception {
        ModelOut model = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":null}", ModelOut.class);
        assertNull(model.supportedParameters);
        assertFalse(model.supportsParameter("temperature"));
    }

    @Test
    void modelProviderOutReadsSupportedParameters() throws Exception {
        String json = "{\"provider\":\"openai\",\"supported_parameters\":[\"n\",\"size\"]}";
        ModelProviderOut row = mapper.readValue(json, ModelProviderOut.class);
        assertEquals("openai", row.provider);
        assertTrue(row.supportsParameter("size"));
    }

    @Test
    void errorDetailReadsParameterError() throws Exception {
        String json = "{\"message\":\"unsupported\",\"code\":\"unsupported_parameter\",\"parameter_error\":{\"parameter\":\"top_p\"}}";
        ErrorDetail detail = mapper.readValue(json, ErrorDetail.class);
        assertTrue(detail.isParameterError());
        assertEquals("top_p", detail.parameterError.get("parameter").asText());
    }

    @Test
    void errorDetailWithoutParameterError() throws Exception {
        ErrorDetail detail = mapper.readValue("{\"message\":\"bad\"}", ErrorDetail.class);
        assertFalse(detail.isParameterError());
        assertNull(detail.parameterError);
    }
}
