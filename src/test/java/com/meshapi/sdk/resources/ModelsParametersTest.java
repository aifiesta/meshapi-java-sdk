package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meshapi.sdk.types.models.ModelParameters;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ModelsParametersTest {

    @Test
    void parametersPathKeepsSlashLiteral() {
        assertEquals("/v1/models/openai/gpt-4o-mini/parameters",
                ModelsResource.parametersPath("openai/gpt-4o-mini"));
    }

    @Test
    void parametersPathEncodesReservedCharacters() {
        assertEquals("/v1/models/a%20b%3Fc/parameters", ModelsResource.parametersPath("a b?c"));
    }

    @Test
    void parametersPathRejectsEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(""));
    }

    @Test
    void searchQueryRepeatsParameter() {
        assertEquals("parameter=temperature&parameter=top_p",
                ModelsResource.searchQuery(null, List.of("temperature", "top_p")));
    }

    @Test
    void searchQueryIsNullWhenEmpty() {
        assertNull(ModelsResource.searchQuery(null, null));
    }

    @Test
    void deserializesProviderDefaults() throws Exception {
        String json = "{\"model_id\":\"openai/gpt-4o-mini\",\"parameters\":[{\"name\":\"temperature\","
                + "\"provider_defaults\":[{\"provider\":\"openai\",\"value\":1,\"source\":\"doc\","
                + "\"source_url\":\"https://example.com/docs\"}],\"extra\":true}]}";
        ModelParameters p = new ObjectMapper().readValue(json, ModelParameters.class);
        assertEquals("openai/gpt-4o-mini", p.modelId);
        assertEquals("temperature", p.parameters.get(0).name);
        assertEquals("openai", p.parameters.get(0).providerDefaults.get(0).provider);
        assertEquals(1, p.parameters.get(0).providerDefaults.get(0).value.asInt());
        assertEquals("doc", p.parameters.get(0).providerDefaults.get(0).source);
        assertEquals("https://example.com/docs", p.parameters.get(0).providerDefaults.get(0).sourceUrl);
    }
}
