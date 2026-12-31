package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ModelsResourceQueryTest {

    @Test
    void searchQueryRepeatsParameter() {
        String qs = ModelsResource.searchQuery(null, List.of("seed", "tools"));
        assertEquals("parameter=seed&parameter=tools", qs);
    }

    @Test
    void searchQueryEncodesAndSkipsNullNames() {
        String qs = ModelsResource.searchQuery(null, Arrays.asList("response format", null));
        assertEquals("parameter=response%20format", qs);
    }

    @Test
    void searchQueryIsNullWhenEmpty() {
        assertNull(ModelsResource.searchQuery(null, null));
        assertNull(ModelsResource.searchQuery(null, List.of()));
    }

    @Test
    void parametersPathKeepsSlashLiteral() {
        assertEquals("/v1/models/openai/gpt-4o-mini/parameters",
                ModelsResource.parametersPath("openai/gpt-4o-mini"));
    }

    @Test
    void parametersPathEncodesReservedCharacters() {
        assertEquals("/v1/models/a%20b%3Fc/parameters", ModelsResource.parametersPath("a b?c"));
    }
}
