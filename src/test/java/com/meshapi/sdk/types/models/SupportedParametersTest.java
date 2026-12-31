package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupportedParametersTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void modelOutReadsSupportedParameters() throws Exception {
        ModelOut m = mapper.readValue(
                "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"top_p\"]}",
                ModelOut.class);
        assertEquals("openai/gpt-4o-mini", m.id);
        assertEquals(List.of("temperature", "top_p"), m.supportedParameters);
    }

    @Test
    void modelOutSupportedParametersMayBeNull() throws Exception {
        ModelOut m = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":null}", ModelOut.class);
        assertNull(m.supportedParameters);
    }

    @Test
    void providerRowReadsSupportedParameters() throws Exception {
        ModelProviderOut p = mapper.readValue(
                "{\"provider\":\"anthropic\",\"supported_parameters\":[\"max_tokens\"]}",
                ModelProviderOut.class);
        assertEquals("anthropic", p.provider);
        assertEquals(List.of("max_tokens"), p.supportedParameters);
    }
}
