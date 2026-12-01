package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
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
        assertFalse(model.supportsParameter("seed"));
    }

    @Test
    void modelOutNullSupportedParametersMeansUnknown() throws Exception {
        ModelOut model = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":null}", ModelOut.class);
        assertNull(model.supportedParameters);
        assertFalse(model.supportsParameter("temperature"));
    }

    @Test
    void modelOutMissingSupportedParametersIsNull() throws Exception {
        ModelOut model = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\"}", ModelOut.class);
        assertNull(model.supportedParameters);
    }

    @Test
    void providerRowReadsItsOwnList() throws Exception {
        String json = "{\"provider\":\"openai\",\"supported_parameters\":[\"max_tokens\"]}";
        ModelProviderOut row = mapper.readValue(json, ModelProviderOut.class);
        assertEquals("openai", row.provider);
        assertTrue(row.supportsParameter("max_tokens"));
        assertFalse(row.supportsParameter(null));
    }

    @Test
    void providerRowNullListIsUnknown() throws Exception {
        ModelProviderOut row = mapper.readValue("{\"provider\":\"openai\"}", ModelProviderOut.class);
        assertNull(row.supportedParameters);
        assertFalse(row.supportsParameter("max_tokens"));
    }
}
