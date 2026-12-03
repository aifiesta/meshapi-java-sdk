package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupportedParametersTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void modelOutReadsSupportedParameters() throws Exception {
        String json = "{\"id\":\"openai/gpt-4o-mini\",\"object\":\"model\","
                + "\"supported_parameters\":[\"temperature\",\"top_p\"],\"extra\":1}";
        ModelOut model = mapper.readValue(json, ModelOut.class);
        assertEquals("openai/gpt-4o-mini", model.id);
        assertEquals(List.of("temperature", "top_p"), model.supportedParameters);
        assertTrue(model.supportsParameter("top_p"));
        assertFalse(model.supportsParameter("seed"));
    }

    @Test
    void modelOutNullSupportedParameters() throws Exception {
        ModelOut model = mapper.readValue(
                "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":null}", ModelOut.class);
        assertNull(model.supportedParameters);
        assertFalse(model.supportsParameter("temperature"));
    }

    @Test
    void providerRowReadsSupportedParameters() throws Exception {
        String json = "{\"provider\":\"anthropic\",\"supported_parameters\":[\"temperature\"]}";
        ModelProviderOut row = mapper.readValue(json, ModelProviderOut.class);
        assertEquals("anthropic", row.provider);
        assertTrue(row.supportsParameter("temperature"));
    }

    @Test
    void providerRowMissingSupportedParameters() throws Exception {
        ModelProviderOut row = mapper.readValue("{\"provider\":\"anthropic\"}", ModelProviderOut.class);
        assertNull(row.supportedParameters);
    }
}
