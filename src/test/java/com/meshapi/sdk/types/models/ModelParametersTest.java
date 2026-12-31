package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void readsListOfParameters() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\","
                + "\"parameters\":[{\"name\":\"temperature\"},{\"name\":\"tools\"}],"
                + "\"other\":1}";
        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);
        assertEquals("openai/gpt-4o-mini", p.modelId);
        assertTrue(p.parameters.isArray());
        assertEquals("temperature", p.parameters.get(0).get("name").asText());
        assertEquals(1, p.extra.get("other"));
    }

    @Test
    void readsObjectOfParameters() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"parameters\":{\"temperature\":{}}}";
        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);
        assertTrue(p.parameters.isObject());
        assertTrue(p.parameters.has("temperature"));
    }
}
