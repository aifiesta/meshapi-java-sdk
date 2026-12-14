package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void deserializesParameterReference() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":true,"
                + "\"parameters\":[{\"name\":\"seed\",\"description\":\"Sampling seed\","
                + "\"schema\":{\"type\":\"integer\"},\"defaults\":{\"/v1/chat/completions\":null},"
                + "\"support\":\"some\",\"providers\":[\"openai\"],\"extra\":1}]}";

        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);

        assertEquals("openai/gpt-4o-mini", p.modelId);
        assertTrue(p.published);
        assertEquals(1, p.parameters.size());
        ModelParameter seed = p.parameters.get(0);
        assertEquals("seed", seed.name);
        assertEquals("some", seed.support);
        assertEquals("integer", seed.schema.get("type").asText());
        assertTrue(seed.defaults.containsKey("/v1/chat/completions"));
        assertEquals("openai", seed.providers.get(0));
    }

    @Test
    void unknownSupportHasNoProviders() throws Exception {
        String json = "{\"published\":false,\"parameters\":[{\"name\":\"top_k\",\"support\":\"unknown\",\"providers\":[]}]}";

        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);

        assertFalse(p.published);
        assertEquals("unknown", p.parameters.get(0).support);
        assertTrue(p.parameters.get(0).providers.isEmpty());
    }
}
