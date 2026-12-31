package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelsResourcePathTest {

    @Test
    void keepsSlashLiteral() {
        assertEquals("/v1/models/openai/gpt-4o-mini", ModelsResource.modelPath("openai/gpt-4o-mini"));
    }

    @Test
    void encodesOtherReservedCharacters() {
        assertEquals("/v1/models/a%20b%3Fc", ModelsResource.modelPath("a b?c"));
    }

    @Test
    void rejectsEmptyId() {
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.modelPath(""));
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.modelPath(null));
    }
}
