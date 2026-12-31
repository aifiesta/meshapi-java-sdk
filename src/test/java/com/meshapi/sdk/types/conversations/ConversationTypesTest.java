package com.meshapi.sdk.types.conversations;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConversationTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void buildsConversationPaths() {
        assertEquals("/v1/conversations", ConversationPaths.list());
        assertEquals("/v1/conversations", ConversationPaths.create());
        assertEquals("/v1/conversations/conv_1", ConversationPaths.conversation("conv_1"));
        assertEquals("/v1/conversations/conv_1/items", ConversationPaths.items("conv_1"));
        assertEquals("/v1/conversations/conv_1/compact", ConversationPaths.compact("conv_1"));
        assertEquals("/v1/conversations/conv_1/turns/turn_2/close", ConversationPaths.closeTurn("conv_1", "turn_2"));
    }

    @Test
    void encodesPathSegments() {
        assertEquals("/v1/conversations/a%20b%2Fc", ConversationPaths.conversation("a b/c"));
    }

    @Test
    void rejectsBlankIds() {
        assertThrows(IllegalArgumentException.class, () -> ConversationPaths.conversation(" "));
        assertThrows(IllegalArgumentException.class, () -> ConversationPaths.closeTurn("conv_1", null));
    }

    @Test
    void deserializesConversationAndKeepsOtherFields() throws Exception {
        Conversation c = mapper.readValue("{\"id\":\"conv_1\",\"object\":\"conversation\"}", Conversation.class);
        assertEquals("conv_1", c.id);
        assertEquals("conversation", c.getAdditionalProperties().get("object"));
    }
}
