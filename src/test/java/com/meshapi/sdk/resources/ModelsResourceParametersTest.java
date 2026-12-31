package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.models.ModelParameter;
import com.meshapi.sdk.types.models.ModelParameters;
import com.meshapi.sdk.types.models.ProviderDefault;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelsResourceParametersTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void parametersPathKeepsSlashLiteral() {
        assertEquals("/v1/models/openai/gpt-4o-mini/parameters",
                ModelsResource.parametersPath("openai/gpt-4o-mini"));
    }

    @Test
    void parametersPathEncodesReservedCharacters() {
        assertEquals("/v1/models/openai/gpt%204o%3Fx/parameters",
                ModelsResource.parametersPath("openai/gpt 4o?x"));
    }

    @Test
    void parametersPathRejectsEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(""));
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(null));
    }

    @Test
    void deserializesProviderDefaults() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"parameters\":[{\"name\":\"temperature\","
                + "\"provider_defaults\":[{\"provider\":\"openai\",\"value\":1,\"source\":\"doc\","
                + "\"source_url\":\"https://example.com/docs\"}],\"extra\":true}]}";

        ModelParameters out = MAPPER.readValue(json, ModelParameters.class);

        assertEquals("openai/gpt-4o-mini", out.modelId);
        assertEquals(1, out.parameters.size());
        ModelParameter p = out.parameters.get(0);
        assertEquals("temperature", p.name);
        ProviderDefault d = p.providerDefaults.get(0);
        assertEquals("openai", d.provider);
        assertTrue(d.value.isNumber());
        assertEquals(1, d.value.asInt());
        assertEquals("doc", d.source);
        assertEquals("https://example.com/docs", d.sourceUrl);
    }

    @Test
    void missingProviderDefaultsIsNull() throws Exception {
        ModelParameters out = MAPPER.readValue(
                "{\"parameters\":[{\"name\":\"top_p\"}]}", ModelParameters.class);
        assertNull(out.parameters.get(0).providerDefaults);
    }
}
