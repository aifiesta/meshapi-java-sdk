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

        JsonNode node = mapper.readTree(mapper.writeValueAsString(block));

        assertEquals("redacted_thinking", node.get("type").asText());
        assertEquals("opaque", node.get("data").asText());
    }

    @Test
    void deserialisesAndIgnoresUnknownFields() throws Exception {
        String json = "{\"type\":\"redacted_thinking\",\"data\":\"abc\",\"extra\":1}";

        RedactedThinkingBlock block = mapper.readValue(json, RedactedThinkingBlock.class);

        assertEquals(RedactedThinkingBlock.TYPE, block.type);
        assertEquals("abc", block.data);
    }

    @Test
    void roundTripIsEqual() throws Exception {
        RedactedThinkingBlock block = RedactedThinkingBlock.builder().data("xyz").build();

        RedactedThinkingBlock back = mapper.readValue(mapper.writeValueAsString(block), RedactedThinkingBlock.class);

        assertEquals(block, back);
    }

    @Test
    void buildRequiresData() {
        assertThrows(IllegalStateException.class, () -> RedactedThinkingBlock.builder().build());
    }
}
