package com.meshapi.sdk.types.chat;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WebSearchOptionsTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serialisesSearchContextSize() throws Exception {
        WebSearchOptions options = WebSearchOptions.builder().searchContextSize("medium").build();
        assertEquals("{\"search_context_size\":\"medium\"}", mapper.writeValueAsString(options));
    }

    @Test
    void omitsUnsetFields() throws Exception {
        assertEquals("{}", mapper.writeValueAsString(WebSearchOptions.builder().build()));
    }

    @Test
    void roundTrips() throws Exception {
        WebSearchOptions parsed = mapper.readValue("{\"search_context_size\":\"low\"}", WebSearchOptions.class);
        assertEquals("low", parsed.getSearchContextSize());
    }
}
