package com.meshapi.sdk.resources;

import com.fasterxml.jackson.databind.JsonNode;
import com.meshapi.sdk.types.memories.MemoryBindingRequest;

import java.util.Objects;

/**
 * Memory bindings: {@code /v1/memories/bindings}, plus copying a memory to the organization.
 *
 * <p>Responses are returned as {@link JsonNode} so new response fields are available without an
 * SDK update.
 */
public final class MemoryBindingsResource {

    private static final String BASE = "/v1/memories/bindings";

    private final RequestExecutor executor;

    /**
     * @param executor sends requests to the gateway
     */
    public MemoryBindingsResource(RequestExecutor executor) {
        this.executor = Objects.requireNonNull(executor, "executor must not be null");
    }

    /** Lists memory bindings. {@code GET /v1/memories/bindings}. */
    public JsonNode list() {
        return executor.execute("GET", BASE, null);
    }

    /** Creates a memory binding. {@code POST /v1/memories/bindings}. */
    public JsonNode create(MemoryBindingRequest request) {
        return executor.execute("POST", BASE, Objects.requireNonNull(request, "request must not be null"));
    }

    /** Previews a memory binding without creating it. {@code POST /v1/memories/bindings/preview}. */
    public JsonNode preview(MemoryBindingRequest request) {
        return executor.execute("POST", BASE + "/preview", Objects.requireNonNull(request, "request must not be null"));
    }

    /** Deletes a memory binding. {@code DELETE /v1/memories/bindings/{binding_id}}. */
    public JsonNode delete(String bindingId) {
        return executor.execute("DELETE", BASE + "/" + PathSegments.encode("bindingId", bindingId), null);
    }

    /** Copies a memory to the organization. {@code POST /v1/memories/{slug_or_id}/copy-to-org}. */
    public JsonNode copyToOrg(String slugOrId) {
        return copyToOrg(slugOrId, null);
    }

    /**
     * Copies a memory to the organization with a request body.
     * {@code POST /v1/memories/{slug_or_id}/copy-to-org}.
     *
     * @param request body, or {@code null} to send none
     */
    public JsonNode copyToOrg(String slugOrId, MemoryBindingRequest request) {
        return executor.execute("POST", "/v1/memories/" + PathSegments.encode("slugOrId", slugOrId) + "/copy-to-org", request);
    }
}
