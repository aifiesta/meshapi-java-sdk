package com.meshapi.sdk.resources;

import com.meshapi.sdk.types.conversations.ConversationRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConversationsResourcePathTest {

    private RecordingExecutor executor;
    private ConversationsResource conversations;

    @BeforeEach
    void setUp() {
        executor = new RecordingExecutor();
        conversations = new ConversationsResource(executor);
    }

    @Test
    void createPostsToCollection() {
        ConversationRequest request = ConversationRequest.builder().build();
        conversations.create(request);
        assertEquals("POST", executor.method);
        assertEquals("/v1/conversations", executor.path);
        assertSame(request, executor.body);
    }

    @Test
    void listGetsCollection() {
        conversations.list();
        assertEquals("GET", executor.method);
        assertEquals("/v1/conversations", executor.path);
        assertNull(executor.body);
    }

    @Test
    void retrieveAndDeleteUseConversationPath() {
        conversations.retrieve("conv_1");
        assertEquals("GET", executor.method);
        assertEquals("/v1/conversations/conv_1", executor.path);

        conversations.delete("conv_1");
        assertEquals("DELETE", executor.method);
        assertEquals("/v1/conversations/conv_1", executor.path);
    }

    @Test
    void itemsOperationsUseItemsPath() {
        conversations.listItems("conv_1");
        assertEquals("GET", executor.method);
        assertEquals("/v1/conversations/conv_1/items", executor.path);

        conversations.addItems("conv_1", ConversationRequest.builder().build());
        assertEquals("POST", executor.method);
        assertEquals("/v1/conversations/conv_1/items", executor.path);

        conversations.deleteItems("conv_1");
        assertEquals("DELETE", executor.method);
        assertEquals("/v1/conversations/conv_1/items", executor.path);
    }

    @Test
    void compactAndCloseTurn() {
        conversations.compact("conv_1");
        assertEquals("POST", executor.method);
        assertEquals("/v1/conversations/conv_1/compact", executor.path);
        assertNull(executor.body);

        conversations.closeTurn("conv_1", "turn_2");
        assertEquals("POST", executor.method);
        assertEquals("/v1/conversations/conv_1/turns/turn_2/close", executor.path);
    }

    @Test
    void pathSegmentsAreEncoded() {
        conversations.retrieve("a b/c");
        assertEquals("/v1/conversations/a%20b%2Fc", executor.path);
    }

    @Test
    void blankIdIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> conversations.retrieve(" "));
        assertThrows(NullPointerException.class, () -> conversations.retrieve(null));
    }
}
