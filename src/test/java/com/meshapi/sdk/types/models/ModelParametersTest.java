package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void deserializesParameters() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":true,\"parameters\":["
                + "{\"name\":\"temperature\",\"description\":\"Sampling temperature\","
                + "\"schema\":{\"type\":\"number\"},\"defaults\":{\"chat\":1},"
                + "\"support\":\"all\",\"providers\":[\"openai\"],\"extra\":\"ignored\"},"
                + "{\"name\":\"seed\",\"support\":\"unknown\",\"providers\":[]}]}";

        ModelParameters p = MAPPER.readValue(json, ModelParameters.class);

        assertEquals("openai/gpt-4o-mini", p.modelId);
        assertTrue(p.published);
        assertEquals(2, p.parameters.size());
        ModelParameters.Parameter t = p.parameters.get(0);
        assertEquals("temperature", t.name);
        assertEquals("number", t.schema.get("type"));
        assertEquals(1, t.defaults.get("chat"));
        assertTrue(t.isSupportedByAll());
        ModelParameters.Parameter s = p.parameters.get(1);
        assertFalse(s.isSupportedByAll());
        assertTrue(s.providers.isEmpty());
        assertNull(s.description);
    }

    @Test
    void deserializesProviderDiscount() throws Exception {
        String json = "{\"provider\":\"bedrock\",\"discount_pct\":\"10.00\"}";

        ProviderDiscount d = MAPPER.readValue(json, ProviderDiscount.class);

        assertEquals("bedrock", d.provider);
        assertEquals("10.00", d.discountPct);
    }
}
