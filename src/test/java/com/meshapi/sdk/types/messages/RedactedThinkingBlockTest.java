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
        RedactedThinkingBlock block = RedactedThinkingBlock.builder().data("opaque-123").build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(block));

        assertEquals("redacted_thinking", json.get("type").asText());
        assertEquals("opaque-123", json.get("data").asText());
        assertEquals(2, json.size());
    }

    @Test
    void deserialisesAndIgnoresUnknownFields() throws Exception {
        String body = "{\"type\":\"redacted_thinking\",\"data\":\"abc\",\"extra\":1}";

        RedactedThinkingBlock block = mapper.readValue(body, RedactedThinkingBlock.class);

        assertEquals(RedactedThinkingBlock.TYPE, block.getType());
        assertEquals("abc", block.getData());
    }

    @Test
    void roundTripKeepsDataUnchanged() throws Exception {
        RedactedThinkingBlock original = RedactedThinkingBlock.builder().data("EqQBCgIYAhIM+/=").build();

        RedactedThinkingBlock copy = mapper.readValue(
                mapper.writeValueAsString(original), RedactedThinkingBlock.class);

        assertEquals(original, copy);
    }

    @Test
    void builderRequiresData() {
        assertThrows(IllegalStateException.class, () -> RedactedThinkingBlock.builder().build());
    }
}
