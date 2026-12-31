package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ModelsResourceTest {

    @Test
    void parametersPathKeepsSlashInModelId() {
        assertEquals("/v1/models/openai/gpt-4o-mini/parameters",
                ModelsResource.parametersPath("openai/gpt-4o-mini"));
    }

    @Test
    void parametersPathEncodesReservedCharacters() {
        assertEquals("/v1/models/openai/gpt%204o%3Fx/parameters",
                ModelsResource.parametersPath("openai/gpt 4o?x"));
    }

    @Test
    void parametersPathRejectsBlankModelId() {
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(""));
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(null));
    }

    @Test
    void searchQueryIncludesParameterFilter() {
        assertEquals("parameter=tools", ModelsResource.buildSearchQuery(null, "tools"));
    }

    @Test
    void searchQueryEncodesParameterFilter() {
        assertEquals("parameter=response%20format", ModelsResource.buildSearchQuery(null, "response format"));
    }

    @Test
    void searchQueryIsNullWhenNothingSet() {
        assertNull(ModelsResource.buildSearchQuery(null, null));
    }
}
