package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SupportedParametersTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void modelOutParsesSupportedParameters() throws Exception {
        String json = "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"top_p\"]}";
        ModelOut model = mapper.readValue(json, ModelOut.class);
        assertEquals("openai/gpt-4o-mini", model.id);
        assertEquals(List.of("temperature", "top_p"), model.supportedParameters);
    }

    @Test
    void modelOutSupportedParametersMayBeNull() throws Exception {
        ModelOut model = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":null}", ModelOut.class);
        assertNull(model.supportedParameters);
        ModelOut missing = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\"}", ModelOut.class);
        assertNull(missing.supportedParameters);
    }

    @Test
    void providerRowParsesItsOwnList() throws Exception {
        String json = "{\"provider\":\"openai\",\"supported_parameters\":[\"seed\"],\"unknown\":true}";
        ModelProviderOut row = mapper.readValue(json, ModelProviderOut.class);
        assertEquals("openai", row.provider);
        assertEquals(List.of("seed"), row.supportedParameters);
    }
}
