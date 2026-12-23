package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RedactedThinkingBlockTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serialisesTypeAndData() throws Exception {
        RedactedThinkingBlock block = RedactedThinkingBlock.builder().data("opaque").build();
        JsonNode json = mapper.readTree(mapper.writeValueAsString(block));
        assertEquals("redacted_thinking", json.get("type").asText());
        assertEquals("opaque", json.get("data").asText());
        assertEquals(2, json.size());
    }

    @Test
    void deserialisesAndIgnoresUnknownFields() throws Exception {
        RedactedThinkingBlock block = mapper.readValue(
            "{\"type\":\"redacted_thinking\",\"data\":\"abc\",\"extra\":1}",
            RedactedThinkingBlock.class);
        assertEquals("redacted_thinking", block.type);
        assertEquals("abc", block.data);
    }

    @Test
    void roundTripKeepsDataUnchanged() throws Exception {
        RedactedThinkingBlock original = RedactedThinkingBlock.builder().data("x/y+z==").build();
        RedactedThinkingBlock copy = mapper.readValue(
            mapper.writeValueAsString(original), RedactedThinkingBlock.class);
        assertEquals(original.data, copy.data);
    }

    @Test
    void buildRequiresData() {
        assertThrows(NullPointerException.class, () -> RedactedThinkingBlock.builder().build());
    }
}
