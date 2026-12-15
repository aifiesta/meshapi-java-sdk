package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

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
    void parametersPathRejectsNullModelId() {
        assertThrows(NullPointerException.class, () -> ModelsResource.parametersPath(null));
    }

    @Test
    void searchQuerySendsParameter() {
        assertEquals("parameter=top_k", ModelsResource.searchQuery(null, "top_k"));
    }

    @Test
    void searchQueryEncodesParameter() {
        assertEquals("parameter=a%20b", ModelsResource.searchQuery(null, "a b"));
    }

    @Test
    void searchQueryIsNullWhenNothingIsSet() {
        assertNull(ModelsResource.searchQuery(null, null));
    }
}
