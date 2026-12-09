package com.meshapi.sdk.types;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.models.ModelOut;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelsSupportedParametersTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void readsModelAndProviderSupportedParameters() throws Exception {
        String json = "{\"id\":\"openai/gpt-4o-mini\",\"supported_parameters\":[\"temperature\",\"top_p\"],"
                + "\"providers\":[{\"provider\":\"openai\",\"supported_parameters\":[\"temperature\"]}]}";
        ModelOut m = mapper.readValue(json, ModelOut.class);
        assertTrue(m.supportsParameter("top_p"));
        assertFalse(m.supportsParameter("stop"));
        assertEquals(1, m.providers.size());
        assertTrue(m.providers.get(0).supportsParameter("temperature"));
        assertFalse(m.providers.get(0).supportsParameter("top_p"));
    }

    @Test
    void missingSupportedParametersIsNull() throws Exception {
        ModelOut m = mapper.readValue("{\"id\":\"openai/gpt-4o-mini\"}", ModelOut.class);
        assertNull(m.supportedParameters);
        assertFalse(m.supportsParameter("temperature"));
    }
}
