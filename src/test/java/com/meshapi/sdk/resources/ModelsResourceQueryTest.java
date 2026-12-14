package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelsResourceQueryTest {

    @Test
    void repeatsParameterForEachName() {
        assertEquals("parameter=tools&parameter=seed",
                ModelsResource.searchQuery(null, List.of("tools", "seed")));
    }

    @Test
    void encodesParameterValuesAndSkipsNulls() {
        assertEquals("parameter=a%20b",
                ModelsResource.searchQuery(null, Arrays.asList("a b", null)));
    }

    @Test
    void emptyWhenNoFilters() {
        assertEquals("", ModelsResource.searchQuery(null, null));
    }

    @Test
    void modelIdKeepsSlash() {
        assertEquals("openai/gpt-4o-mini", ModelsResource.encodeModelId("openai/gpt-4o-mini"));
    }
}
