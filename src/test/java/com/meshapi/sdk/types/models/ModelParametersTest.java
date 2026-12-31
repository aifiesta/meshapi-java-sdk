package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static final String JSON = "{"
            + "\"model_id\":\"openai/gpt-4o-mini\","
            + "\"published\":false,"
            + "\"extra\":1,"
            + "\"parameters\":["
            + "{\"name\":\"seed\",\"description\":\"Sampling seed\","
            + "\"schema\":{\"type\":\"integer\"},"
            + "\"defaults\":{\"/v1/chat/completions\":null},"
            + "\"support\":\"all\",\"providers\":[\"openai\"],\"future\":true},"
            + "{\"name\":\"top_k\",\"support\":\"unknown\",\"providers\":[]}"
            + "]}";

    @Test
    void deserializesAndIgnoresUnknownFields() throws Exception {
        ModelParameters mp = MAPPER.readValue(JSON, ModelParameters.class);
        assertEquals("openai/gpt-4o-mini", mp.modelId);
        assertFalse(mp.published);
        assertEquals(2, mp.parameters.size());

        ModelParameter seed = mp.find("SEED");
        assertNotNull(seed);
        assertEquals("integer", seed.schema.get("type").asText());
        assertTrue(seed.defaults.containsKey("/v1/chat/completions"));
        assertTrue(seed.isSupportedEverywhere());
        assertEquals(List.of("openai"), seed.providers);
    }

    @Test
    void unknownSupportNamesNoProvider() throws Exception {
        ModelParameters mp = MAPPER.readValue(JSON, ModelParameters.class);
        ModelParameter topK = mp.find("top_k");
        assertEquals(ModelParameter.SUPPORT_UNKNOWN, topK.support);
        assertTrue(topK.providers.isEmpty());
        assertFalse(topK.isSupportedEverywhere());
    }

    @Test
    void supportedEverywhereListsOnlyAll() throws Exception {
        ModelParameters mp = MAPPER.readValue(JSON, ModelParameters.class);
        assertEquals(List.of("seed"), mp.supportedEverywhere());
        assertNull(mp.find("missing"));
    }
}
