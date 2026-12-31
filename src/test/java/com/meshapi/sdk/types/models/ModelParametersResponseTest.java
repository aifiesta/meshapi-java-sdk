package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelParametersResponseTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void deserializesParameterReference() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":true,\"extra\":1,"
                + "\"parameters\":[{\"name\":\"seed\",\"description\":\"Sampling seed\","
                + "\"support\":\"some\",\"providers\":[\"openai\"],"
                + "\"schema\":{\"type\":\"integer\"},\"defaults\":{\"chat\":null},"
                + "\"spellings\":{\"chat\":\"seed\"}}]}";
        ModelParametersResponse r = MAPPER.readValue(json, ModelParametersResponse.class);
        assertEquals("openai/gpt-4o-mini", r.modelId);
        assertTrue(r.published);
        assertEquals(1, r.parameters.size());
        ModelParameter p = r.parameters.get(0);
        assertEquals("seed", p.name);
        assertEquals(ModelParameter.SUPPORT_SOME, p.support);
        assertEquals("openai", p.providers.get(0));
        assertEquals("integer", p.schema.get("type").asText());
        assertEquals("seed", p.spellings.get("chat"));
    }

    @Test
    void unknownSupportNamesNoProvider() throws Exception {
        String json = "{\"published\":false,\"parameters\":[{\"name\":\"top_k\",\"support\":\"unknown\",\"providers\":[]}]}";
        ModelParametersResponse r = MAPPER.readValue(json, ModelParametersResponse.class);
        assertFalse(r.published);
        assertEquals(ModelParameter.SUPPORT_UNKNOWN, r.parameters.get(0).support);
        assertTrue(r.parameters.get(0).providers.isEmpty());
    }
}
