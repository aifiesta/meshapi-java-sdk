package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ModelsResourceParametersTest {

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
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(" "));
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.parametersPath(null));
    }

    @Test
    void searchQueryRepeatsParameterFilter() {
        assertEquals("parameter=temperature&parameter=top_p",
                ModelsResource.searchQuery(null, List.of("temperature", "top_p")));
    }

    @Test
    void searchQueryIsNullWhenEmpty() {
        assertNull(ModelsResource.searchQuery(null, null));
        assertNull(ModelsResource.searchQuery(null, List.of()));
    }
}
