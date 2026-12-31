package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * Sends one HTTP request to the MeshAPI gateway and returns the parsed JSON body.
 *
 * <p>The {@link ConversationsResource} and {@link MemoryBindingsResource} classes depend on this
 * interface so they can be wired to the client's HTTP layer and tested without a network.
 */
@FunctionalInterface
public interface RequestExecutor {

    /**
     * Executes a request.
     *
     * @param method HTTP method, for example {@code GET}, {@code POST} or {@code DELETE}
     * @param path   request path starting with {@code /v1/}, already URL-encoded
     * @param body   request body to serialise as JSON, or {@code null} for no body
     * @return the parsed JSON response, or {@code null} when the response has no body
     */
    JsonNode execute(String method, String path, Object body);
}
