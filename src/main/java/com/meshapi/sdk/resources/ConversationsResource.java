package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.meshapi.sdk.types.conversations.ConversationRequest;

import java.util.Objects;

/**
 * Stored conversations: {@code /v1/conversations}.
 *
 * <p>Responses are returned as {@link JsonNode} so new response fields are available without an
 * SDK update.
 */
public final class ConversationsResource {

    private static final String BASE = "/v1/conversations";

    private final RequestExecutor executor;

    /**
     * @param executor sends requests to the gateway
     */
    public ConversationsResource(RequestExecutor executor) {
        this.executor = Objects.requireNonNull(executor, "executor must not be null");
    }

    /** Creates a conversation. {@code POST /v1/conversations}. */
    public JsonNode create(ConversationRequest request) {
        return executor.execute("POST", BASE, Objects.requireNonNull(request, "request must not be null"));
    }

    /** Lists conversations. {@code GET /v1/conversations}. */
    public JsonNode list() {
        return executor.execute("GET", BASE, null);
    }

    /** Retrieves one conversation. {@code GET /v1/conversations/{conversation_id}}. */
    public JsonNode retrieve(String conversationId) {
        return executor.execute("GET", conversationPath(conversationId), null);
    }

    /** Deletes a conversation. {@code DELETE /v1/conversations/{conversation_id}}. */
    public JsonNode delete(String conversationId) {
        return executor.execute("DELETE", conversationPath(conversationId), null);
    }

    /** Lists the items of a conversation. {@code GET /v1/conversations/{conversation_id}/items}. */
    public JsonNode listItems(String conversationId) {
        return executor.execute("GET", conversationPath(conversationId) + "/items", null);
    }

    /** Adds items to a conversation. {@code POST /v1/conversations/{conversation_id}/items}. */
    public JsonNode addItems(String conversationId, ConversationRequest request) {
        return executor.execute("POST", conversationPath(conversationId) + "/items",
                Objects.requireNonNull(request, "request must not be null"));
    }

    /** Deletes the items of a conversation. {@code DELETE /v1/conversations/{conversation_id}/items}. */
    public JsonNode deleteItems(String conversationId) {
        return executor.execute("DELETE", conversationPath(conversationId) + "/items", null);
    }

    /** Compacts a conversation. {@code POST /v1/conversations/{conversation_id}/compact}. */
    public JsonNode compact(String conversationId) {
        return compact(conversationId, null);
    }

    /**
     * Compacts a conversation with a request body.
     * {@code POST /v1/conversations/{conversation_id}/compact}.
     *
     * @param request body, or {@code null} to send none
     */
    public JsonNode compact(String conversationId, ConversationRequest request) {
        return executor.execute("POST", conversationPath(conversationId) + "/compact", request);
    }

    /**
     * Closes a turn of a conversation.
     * {@code POST /v1/conversations/{conversation_id}/turns/{turn_id}/close}.
     */
    public JsonNode closeTurn(String conversationId, String turnId) {
        return closeTurn(conversationId, turnId, null);
    }

    /**
     * Closes a turn of a conversation with a request body.
     * {@code POST /v1/conversations/{conversation_id}/turns/{turn_id}/close}.
     *
     * @param request body, or {@code null} to send none
     */
    public JsonNode closeTurn(String conversationId, String turnId, ConversationRequest request) {
        String path = conversationPath(conversationId) + "/turns/" + PathSegments.encode("turnId", turnId) + "/close";
        return executor.execute("POST", path, request);
    }

    private static String conversationPath(String conversationId) {
        return BASE + "/" + PathSegments.encode("conversationId", conversationId);
    }
}
