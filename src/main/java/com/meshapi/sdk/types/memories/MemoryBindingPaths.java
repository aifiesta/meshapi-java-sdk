package com.meshapi.sdk.types.memories;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Request paths for memory bindings and copying a memory to the organization.
 *
 * <p>Path segments are percent-encoded. Blank identifiers are rejected before any request is built.
 */
public final class MemoryBindingPaths {

    /** Base path for {@code GET /v1/memories/bindings} and {@code POST /v1/memories/bindings}. */
    public static final String BINDINGS = "/v1/memories/bindings";

    private MemoryBindingPaths() {
    }

    /** Path for {@code GET /v1/memories/bindings} and {@code POST /v1/memories/bindings}. */
    public static String bindings() {
        return BINDINGS;
    }

    /**
     * Path for {@code DELETE /v1/memories/bindings/{binding_id}}.
     *
     * @param bindingId the binding id
     * @return the request path
     */
    public static String binding(String bindingId) {
        return BINDINGS + "/" + encode("bindingId", bindingId);
    }

    /** Path for {@code POST /v1/memories/bindings/preview}. */
    public static String preview() {
        return BINDINGS + "/preview";
    }

    /**
     * Path for {@code POST /v1/memories/{slug_or_id}/copy-to-org}.
     *
     * @param slugOrId the memory slug or id
     * @return the request path
     */
    public static String copyToOrg(String slugOrId) {
        return "/v1/memories/" + encode("slugOrId", slugOrId) + "/copy-to-org";
    }

    static String encode(String name, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
