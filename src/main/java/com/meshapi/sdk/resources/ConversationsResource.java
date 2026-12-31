package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.meshapi.sdk.types.common.RequestBody;

import java.util.Map;

/**
 * Stored conversations: create, list, read, delete, manage items, compact and close turns.
 */
public final class ConversationsResource {

    private static final String BASE = "/v1/conversations";

    private final ApiTransport http;

    /** @param http transport used for requests */
    public ConversationsResource(ApiTransport http) {
        this.http = http;
    }

    /** Creates a conversation. {@code POST /v1/conversations}. */
    public JsonNode create(RequestBody body) {
        return http.post(BASE, body, JsonNode.class);
    }

    /** Lists conversations. {@code GET /v1/conversations}. */
    public JsonNode list(Map<String, String> query) {
        return http.get(BASE, query, JsonNode.class);
    }

    /** Gets a conversation. {@code GET /v1/conversations/{conversation_id}}. */
    public JsonNode get(String conversationId) {
        return http.get(path(conversationId), null, JsonNode.class);
    }

    /** Deletes a conversation. {@code DELETE /v1/conversations/{conversation_id}}. */
    public JsonNode delete(String conversationId) {
        return http.delete(path(conversationId), JsonNode.class);
    }

    /** Lists items. {@code GET /v1/conversations/{conversation_id}/items}. */
    public JsonNode listItems(String conversationId, Map<String, String> query) {
        return http.get(path(conversationId) + "/items", query, JsonNode.class);
    }

    /** Adds items. {@code POST /v1/conversations/{conversation_id}/items}. */
    public JsonNode addItems(String conversationId, RequestBody body) {
        return http.post(path(conversationId) + "/items", body, JsonNode.class);
    }

    /** Deletes items. {@code DELETE /v1/conversations/{conversation_id}/items}. */
    public JsonNode deleteItems(String conversationId) {
        return http.delete(path(conversationId) + "/items", JsonNode.class);
    }

    /** Compacts a conversation. {@code POST /v1/conversations/{conversation_id}/compact}. */
    public JsonNode compact(String conversationId, RequestBody body) {
        return http.post(path(conversationId) + "/compact", body, JsonNode.class);
    }

    /**
     * Closes a turn. {@code POST /v1/conversations/{conversation_id}/turns/{turn_id}/close}.
     */
    public JsonNode closeTurn(String conversationId, String turnId) {
        return http.post(path(conversationId) + "/turns/" + Paths.segment("turnId", turnId) + "/close",
                null, JsonNode.class);
    }

    private static String path(String conversationId) {
        return BASE + "/" + Paths.segment("conversationId", conversationId);
    }
}
