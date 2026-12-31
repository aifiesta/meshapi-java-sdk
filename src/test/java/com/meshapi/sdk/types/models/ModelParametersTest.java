package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void deserializesParameterReference() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":true,\"extra\":1,"
                + "\"parameters\":[{\"name\":\"temperature\",\"description\":\"Sampling temperature\","
                + "\"schema\":{\"type\":\"number\"},\"defaults\":{\"chat\":1.0},"
                + "\"spellings\":{\"chat\":\"temperature\"},\"support\":\"all\","
                + "\"providers\":[\"openai\"]},"
                + "{\"name\":\"seed\",\"support\":\"unknown\",\"providers\":[]}]}";

        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);

        assertEquals("openai/gpt-4o-mini", p.modelId);
        assertTrue(p.published);
        assertEquals(2, p.parameters.size());
        ModelParameter t = p.parameters.get(0);
        assertEquals("temperature", t.name);
        assertEquals("number", t.schema.get("type").asText());
        assertEquals(1.0, ((Number) t.defaults.get("chat")).doubleValue());
        assertEquals("temperature", t.spellings.get("chat"));
        assertEquals("all", t.support);
        assertEquals("openai", t.providers.get(0));
        ModelParameter s = p.parameters.get(1);
        assertEquals("unknown", s.support);
        assertTrue(s.providers.isEmpty());
    }
}
