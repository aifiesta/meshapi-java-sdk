package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ModelsResourceQueryTest {

    @Test
    void parameterIsRepeatedPerName() {
        String qs = ModelsResource.searchQuery(null, List.of("tools", "response_format"));
        assertEquals("parameter=tools&parameter=response_format", qs);
    }

    @Test
    void parameterValuesAreEncoded() {
        String qs = ModelsResource.searchQuery(null, List.of("a b"));
        assertEquals("parameter=a%20b", qs);
    }

    @Test
    void noFiltersGivesNullQuery() {
        assertNull(ModelsResource.searchQuery(null, null));
        assertNull(ModelsResource.searchQuery(null, List.of()));
    }
}
