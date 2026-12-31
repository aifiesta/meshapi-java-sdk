package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupportedParametersTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void modelOutReadsSupportedParameters() throws Exception {
        String json = "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"top_p\"]}";
        ModelOut model = mapper.readValue(json, ModelOut.class);
        assertEquals("openai/gpt-4o-mini", model.id);
        assertEquals(List.of("temperature", "top_p"), model.supportedParameters);
        assertTrue(model.supportsParameter("temperature"));
        assertFalse(model.supportsParameter("reasoning_effort"));
    }

    @Test
    void modelOutWithoutSupportedParameters() throws Exception {
        ModelOut model = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\"}", ModelOut.class);
        assertNull(model.supportedParameters);
        assertFalse(model.supportsParameter("temperature"));
    }

    @Test
    void modelProviderOutReadsSupportedParameters() throws Exception {
        String json = "{\"supported_parameters\":[\"stop\"],\"extra\":1}";
        ModelProviderOut provider = mapper.readValue(json, ModelProviderOut.class);
        assertEquals(List.of("stop"), provider.supportedParameters);
        assertTrue(provider.supportsParameter("stop"));
    }
}
