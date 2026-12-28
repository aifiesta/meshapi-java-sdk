package com.meshapi.sdk.resources;

import com.meshapi.sdk.types.common.RequestBody;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ConversationsResourceTest {

    private final FakeTransport http = new FakeTransport();
    private final ConversationsResource conversations = new ConversationsResource(http);

    @Test
    void createPostsBody() {
        RequestBody body = RequestBody.builder().field("metadata", "x").build();
        conversations.create(body);
        assertEquals("POST", http.method);
        assertEquals("/v1/conversations", http.path);
        assertSame(body, http.body);
    }

    @Test
    void getAndDeleteUseConversationPath() {
        conversations.get("conv_1");
        assertEquals("GET", http.method);
        assertEquals("/v1/conversations/conv_1", http.path);
        conversations.delete("conv_1");
        assertEquals("DELETE", http.method);
        assertEquals("/v1/conversations/conv_1", http.path);
    }

    @Test
    void itemsPaths() {
        conversations.listItems("conv_1", null);
        assertEquals("/v1/conversations/conv_1/items", http.path);
        conversations.deleteItems("conv_1");
        assertEquals("DELETE", http.method);
        assertEquals("/v1/conversations/conv_1/items", http.path);
    }

    @Test
    void compactAndCloseTurn() {
        conversations.compact("conv_1", null);
        assertEquals("/v1/conversations/conv_1/compact", http.path);
        conversations.closeTurn("conv_1", "turn/2");
        assertEquals("POST", http.method);
        assertEquals("/v1/conversations/conv_1/turns/turn%2F2/close", http.path);
    }
}
