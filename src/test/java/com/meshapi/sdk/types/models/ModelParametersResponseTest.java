package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelParametersResponseTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void deserializesParametersAndIgnoresUnknownFields() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":true,\"extra\":1,"
                + "\"parameters\":["
                + "{\"name\":\"seed\",\"description\":\"Sampling seed\",\"schema\":{\"type\":\"integer\"},"
                + "\"defaults\":{\"chat\":null},\"support\":\"all\",\"providers\":[\"openai\"],\"future\":\"x\"},"
                + "{\"name\":\"top_k\",\"support\":\"unknown\",\"providers\":[]}"
                + "]}";

        ModelParametersResponse resp = MAPPER.readValue(json, ModelParametersResponse.class);

        assertEquals("openai/gpt-4o-mini", resp.modelId);
        assertTrue(resp.published);
        assertEquals(2, resp.parameters.size());

        ModelParameter seed = resp.parameters.get(0);
        assertEquals("seed", seed.name);
        assertEquals("integer", seed.schema.get("type").asText());
        assertTrue(seed.defaults.containsKey("chat"));
        assertTrue(seed.isSupportedByAll());
        assertEquals("openai", seed.providers.get(0));

        ModelParameter topK = resp.parameters.get(1);
        assertEquals(ModelParameter.SUPPORT_UNKNOWN, topK.support);
        assertFalse(topK.isSupportedByAll());
        assertTrue(topK.providers.isEmpty());
    }
}
