package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelOutTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesSupportedParametersOnModelAndProvider() throws Exception {
        String json = "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"top_p\"],"
                + "\"providers\":[{\"provider\":\"openai\",\"supported_parameters\":[\"temperature\"]}],\"extra\":1}";
        ModelOut m = mapper.readValue(json, ModelOut.class);
        assertEquals("openai/gpt-4o-mini", m.id);
        assertEquals(List.of("temperature", "top_p"), m.supportedParameters);
        assertEquals(1, m.providers.size());
        assertEquals(List.of("temperature"), m.providers.get(0).supportedParameters);
    }

    @Test
    void supportedParametersMayBeNull() throws Exception {
        ModelOut m = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":null}", ModelOut.class);
        assertNull(m.supportedParameters);
    }
}
