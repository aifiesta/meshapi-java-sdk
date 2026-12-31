package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.models.ModelParameter;
import com.meshapi.sdk.types.models.ModelParametersResponse;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelsResourceParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void searchQueryRepeatsParameter() {
        String qs = ModelsResource.buildSearchQuery(null, Arrays.asList("tools", "seed"));
        assertEquals("parameter=tools&parameter=seed", qs);
    }

    @Test
    void searchQueryEncodesParameterValues() {
        String qs = ModelsResource.buildSearchQuery(null, List.of("a b&c"));
        assertEquals("parameter=a%20b%26c", qs);
    }

    @Test
    void searchQueryIsNullWhenEmpty() {
        assertNull(ModelsResource.buildSearchQuery(null, null));
        assertNull(ModelsResource.buildSearchQuery(null, List.of()));
    }

    @Test
    void parametersPathKeepsSlashLiteral() {
        assertEquals("/v1/models/openai/gpt-4o-mini/parameters",
                ModelsResource.parametersPath("openai/gpt-4o-mini"));
    }

    @Test
    void parametersResponseDeserialises() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"published\":false,"
                + "\"parameters\":[{\"name\":\"seed\",\"description\":\"Sampling seed\","
                + "\"support\":\"some\",\"providers\":[\"openai\"],"
                + "\"defaults\":{\"/v1/chat/completions\":null},\"schema\":{\"type\":\"integer\"}}],"
                + "\"future_field\":1}";
        ModelParametersResponse resp = MAPPER.readValue(json, ModelParametersResponse.class);
        assertEquals("openai/gpt-4o-mini", resp.modelId);
        assertFalse(resp.published);
        assertEquals(1, resp.parameters.size());
        ModelParameter p = resp.parameters.get(0);
        assertEquals("seed", p.name);
        assertEquals("some", p.support);
        assertEquals(List.of("openai"), p.providers);
        assertTrue(p.defaults.containsKey("/v1/chat/completions"));
        assertTrue(p.additionalProperties.containsKey("schema"));
        assertTrue(resp.additionalProperties.containsKey("future_field"));
    }
}
