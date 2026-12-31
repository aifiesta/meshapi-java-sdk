package com.meshapi.sdk.types.messages;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RedactedThinkingBlockTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serialisesTypeAndData() throws Exception {
        RedactedThinkingBlock block = RedactedThinkingBlock.builder().data("abc123").build();

        JsonNode node = mapper.readTree(mapper.writeValueAsString(block));

        assertEquals("redacted_thinking", node.get("type").asText());
        assertEquals("abc123", node.get("data").asText());
        assertEquals(2, node.size());
    }

    @Test
    void deserialisesAndIgnoresUnknownFields() throws Exception {
        String json = "{\"type\":\"redacted_thinking\",\"data\":\"xyz\",\"extra\":1}";

        RedactedThinkingBlock block = mapper.readValue(json, RedactedThinkingBlock.class);

        assertEquals(RedactedThinkingBlock.TYPE, block.type);
        assertEquals("xyz", block.data);
    }

    @Test
    void roundTripKeepsPayloadUnchanged() throws Exception {
        RedactedThinkingBlock original = RedactedThinkingBlock.of("EmwKAhgBEgy3va3pzix/LafPsn4a");

        RedactedThinkingBlock copy = mapper.readValue(
                mapper.writeValueAsString(original), RedactedThinkingBlock.class);

        assertEquals(original, copy);
    }

    @Test
    void buildRequiresData() {
        assertThrows(IllegalStateException.class, () -> RedactedThinkingBlock.builder().build());
    }

    @Test
    void toStringDoesNotExposePayload() {
        RedactedThinkingBlock block = RedactedThinkingBlock.of("secret-payload");

        assertFalse(block.toString().contains("secret-payload"));
    }
}
