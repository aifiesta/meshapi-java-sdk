package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.meshapi.sdk.types.common.RequestBody;

import java.util.Map;

/** Memory bindings: bind memories and preview what a binding applies to. */
public final class MemoryBindingsResource {

    private static final String BASE = "/v1/memories/bindings";

    private final ApiTransport http;

    /** @param http transport used for requests */
    public MemoryBindingsResource(ApiTransport http) {
        this.http = http;
    }

    /** Creates a binding. {@code POST /v1/memories/bindings}. */
    public JsonNode create(RequestBody body) {
        return http.post(BASE, body, JsonNode.class);
    }

    /** Lists bindings. {@code GET /v1/memories/bindings}. */
    public JsonNode list(Map<String, String> query) {
        return http.get(BASE, query, JsonNode.class);
    }

    /** Deletes a binding. {@code DELETE /v1/memories/bindings/{binding_id}}. */
    public JsonNode delete(String bindingId) {
        return http.delete(BASE + "/" + Paths.segment("bindingId", bindingId), JsonNode.class);
    }

    /** Previews a binding. {@code POST /v1/memories/bindings/preview}. */
    public JsonNode preview(RequestBody body) {
        return http.post(BASE + "/preview", body, JsonNode.class);
    }

    /**
     * Copies a memory to the organization. {@code POST /v1/memories/{slug_or_id}/copy-to-org}.
     */
    public JsonNode copyToOrg(String slugOrId) {
        return http.post("/v1/memories/" + Paths.segment("slugOrId", slugOrId) + "/copy-to-org",
                null, JsonNode.class);
    }
}
