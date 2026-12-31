package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RedactedThinkingBlockTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serialisesWithTypeAndData() throws Exception {
        RedactedThinkingBlock block = RedactedThinkingBlock.builder()
                .data("EmwKAhgBEgy3va3pzix")
                .build();

        JsonNode json = mapper.readTree(mapper.writeValueAsString(block));

        assertEquals("redacted_thinking", json.get("type").asText());
        assertEquals("EmwKAhgBEgy3va3pzix", json.get("data").asText());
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
    void roundTripsUnchanged() throws Exception {
        RedactedThinkingBlock original = RedactedThinkingBlock.builder().data("opaque").build();

        RedactedThinkingBlock copy = mapper.readValue(
                mapper.writeValueAsString(original), RedactedThinkingBlock.class);

        assertEquals(original, copy);
    }

    @Test
    void buildRequiresData() {
        assertThrows(IllegalStateException.class, () -> RedactedThinkingBlock.builder().build());
    }
}
