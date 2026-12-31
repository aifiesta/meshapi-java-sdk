package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void deserializesParameters() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":true,\"parameters\":["
                + "{\"name\":\"seed\",\"description\":\"Sampling seed\",\"support\":\"some\","
                + "\"providers\":[\"openai\"],\"schema\":{\"type\":\"integer\"},"
                + "\"defaults\":{\"/v1/chat/completions\":null},"
                + "\"spellings\":{\"/v1/chat/completions\":\"seed\"}},"
                + "{\"name\":\"top_k\",\"support\":\"unknown\",\"providers\":[]}]}";

        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);

        assertEquals("openai/gpt-4o-mini", p.modelId);
        assertTrue(p.published);
        assertEquals(2, p.parameters.size());
        ModelParameter seed = p.parameters.get(0);
        assertEquals("seed", seed.name);
        assertEquals("some", seed.support);
        assertEquals("openai", seed.providers.get(0));
        assertEquals("integer", seed.schema.get("type"));
        assertTrue(seed.defaults.containsKey("/v1/chat/completions"));
        assertEquals("seed", seed.spellings.get("/v1/chat/completions"));
        assertEquals("unknown", p.parameters.get(1).support);
        assertTrue(p.parameters.get(1).providers.isEmpty());
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"published\":false,\"extra\":1,\"parameters\":[{\"name\":\"tools\",\"new_field\":\"x\"}]}";

        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);

        assertFalse(p.published);
        assertNotNull(p.parameters);
        assertEquals("tools", p.parameters.get(0).name);
    }
}
