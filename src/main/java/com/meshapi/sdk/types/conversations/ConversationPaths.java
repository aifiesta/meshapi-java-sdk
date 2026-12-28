package com.meshapi.sdk.types.conversations;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Request paths for the stored conversation endpoints under {@code /v1/conversations}.
 *
 * <p>Path segments are percent-encoded. Blank identifiers are rejected before any request is built.
 */
public final class ConversationPaths {

    /** Base path for {@code GET /v1/conversations} and {@code POST /v1/conversations}. */
    public static final String BASE = "/v1/conversations";

    private ConversationPaths() {
    }

    /** Path for {@code GET /v1/conversations}. */
    public static String list() {
        return BASE;
    }

    /** Path for {@code POST /v1/conversations}. */
    public static String create() {
        return BASE;
    }

    /**
     * Path for {@code GET} and {@code DELETE /v1/conversations/{conversation_id}}.
     *
     * @param conversationId the conversation id
     * @return the request path
     */
    public static String conversation(String conversationId) {
        return BASE + "/" + encode("conversationId", conversationId);
    }

    /**
     * Path for {@code GET}, {@code POST} and {@code DELETE /v1/conversations/{conversation_id}/items}.
     *
     * @param conversationId the conversation id
     * @return the request path
     */
    public static String items(String conversationId) {
        return conversation(conversationId) + "/items";
    }

    /**
     * Path for {@code POST /v1/conversations/{conversation_id}/compact}.
     *
     * @param conversationId the conversation id
     * @return the request path
     */
    public static String compact(String conversationId) {
        return conversation(conversationId) + "/compact";
    }

    /**
     * Path for {@code POST /v1/conversations/{conversation_id}/turns/{turn_id}/close}.
     *
     * @param conversationId the conversation id
     * @param turnId the turn id
     * @return the request path
     */
    public static String closeTurn(String conversationId, String turnId) {
        return conversation(conversationId) + "/turns/" + encode("turnId", turnId) + "/close";
    }

    static String encode(String name, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
