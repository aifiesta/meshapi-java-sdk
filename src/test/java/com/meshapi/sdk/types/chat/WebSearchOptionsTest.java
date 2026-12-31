package com.meshapi.sdk.types.chat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class WebSearchOptionsTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serializesSearchContextSize() throws Exception {
        WebSearchOptions options = WebSearchOptions.builder()
            .searchContextSize(WebSearchOptions.CONTEXT_HIGH)
            .build();
        assertEquals("{\"search_context_size\":\"high\"}", mapper.writeValueAsString(options));
    }

    @Test
    void omitsUnsetFields() throws Exception {
        assertEquals("{}", mapper.writeValueAsString(WebSearchOptions.builder().build()));
    }

    @Test
    void deserializesAndIgnoresUnknownFields() throws Exception {
        WebSearchOptions options = mapper.readValue(
            "{\"search_context_size\":\"low\",\"other\":1}", WebSearchOptions.class);
        assertEquals("low", options.getSearchContextSize());
        assertNull(mapper.readValue("{}", WebSearchOptions.class).getSearchContextSize());
    }
}
