package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ModelsResourceTest {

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
    void parametersPathRejectsBlankId() {
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(""));
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(null));
    }

    @Test
    void searchQueryRepeatsParameterFilter() {
        assertEquals("parameter=temperature&parameter=top_p",
                ModelsResource.buildSearchQuery(null, List.of("temperature", "top_p")));
    }

    @Test
    void searchQueryIsNullWhenEmpty() {
        assertNull(ModelsResource.buildSearchQuery(null, null));
        assertNull(ModelsResource.buildSearchQuery(null, List.of()));
    }
}
