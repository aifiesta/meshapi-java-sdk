package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static final String BODY = "{"
            + "\"model_id\":\"openai/gpt-4o-mini\","
            + "\"published\":true,"
            + "\"extra_field\":1,"
            + "\"parameters\":["
            + "{\"name\":\"temperature\",\"description\":\"Sampling temperature\","
            + "\"schema\":{\"type\":\"number\"},"
            + "\"defaults\":{\"chat\":1.0},"
            + "\"endpoints\":{\"chat\":\"temperature\"},"
            + "\"support\":\"all\",\"providers\":[\"openai\"],\"future\":\"x\"},"
            + "{\"name\":\"seed\",\"support\":\"unknown\",\"providers\":[]}"
            + "]}";

    @Test
    void deserialisesAndIgnoresUnknownFields() throws Exception {
        ModelParameters p = MAPPER.readValue(BODY, ModelParameters.class);
        assertEquals("openai/gpt-4o-mini", p.modelId);
        assertTrue(p.published);
        assertEquals(2, p.parameters.size());

        ModelParameter temp = p.find("temperature");
        assertNotNull(temp);
        assertEquals("Sampling temperature", temp.description);
        assertEquals("number", temp.schema.get("type"));
        assertEquals(1.0, temp.defaults.get("chat"));
        assertEquals("temperature", temp.endpoints.get("chat"));
        assertEquals(List.of("openai"), temp.providers);
        assertTrue(temp.isSupportedByAll());
    }

    @Test
    void unknownSupportHasNoProviders() throws Exception {
        ModelParameters p = MAPPER.readValue(BODY, ModelParameters.class);
        ModelParameter seed = p.find("seed");
        assertTrue(seed.isSupportUnknown());
        assertFalse(seed.isSupportedByAll());
        assertTrue(seed.providers.isEmpty());
    }

    @Test
    void supportedByAllListsOnlyAllParameters() throws Exception {
        ModelParameters p = MAPPER.readValue(BODY, ModelParameters.class);
        assertEquals(List.of("temperature"), p.supportedByAll());
        assertNull(p.find("missing"));
    }

    @Test
    void emptyParametersAreSafe() {
        ModelParameters p = new ModelParameters();
        assertNull(p.find("temperature"));
        assertTrue(p.supportedByAll().isEmpty());
    }
}
