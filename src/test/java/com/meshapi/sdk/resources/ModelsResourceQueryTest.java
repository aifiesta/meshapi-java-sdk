package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ModelsResourceQueryTest {

    @Test
    void appendParametersRepeatsKeyPerName() {
        StringBuilder qs = new StringBuilder();
        ModelsResource.appendParameters(qs, List.of("tools", "response_format"));
        assertEquals("parameter=tools&parameter=response_format", qs.toString());
    }

    @Test
    void appendParametersJoinsExistingQuery() {
        StringBuilder qs = new StringBuilder("q=gpt");
        ModelsResource.appendParameters(qs, List.of("tools"));
        assertEquals("q=gpt&parameter=tools", qs.toString());
    }

    @Test
    void appendParametersSkipsNullBlankAndEmpty() {
        StringBuilder qs = new StringBuilder();
        ModelsResource.appendParameters(qs, null);
        ModelsResource.appendParameters(qs, Collections.emptyList());
        ModelsResource.appendParameters(qs, Arrays.asList(null, " "));
        assertEquals("", qs.toString());
    }

    @Test
    void appendParametersEncodesValues() {
        StringBuilder qs = new StringBuilder();
        ModelsResource.appendParameters(qs, List.of("a b&c"));
        assertEquals("parameter=a%20b%26c", qs.toString());
    }

    @Test
    void modelPathKeepsSlashLiteral() {
        assertEquals("openai/gpt-4o-mini", ModelsResource.modelPath("openai/gpt-4o-mini"));
    }

    @Test
    void modelPathEncodesReservedCharacters() {
        assertEquals("openai/model%20x%3F", ModelsResource.modelPath("openai/model x?"));
    }

    @Test
    void modelPathRejectsBlank() {
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.modelPath(" "));
        assertThrows(IllegalArgumentException.class, () -> ModelsResource.modelPath(null));
    }
}
