package com.meshapi.sdk.resources;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MemoryBindingsResourceTest {

    private final FakeTransport http = new FakeTransport();
    private final MemoryBindingsResource bindings = new MemoryBindingsResource(http);

    @Test
    void paths() {
        bindings.list(null);
        assertEquals("GET", http.method);
        assertEquals("/v1/memories/bindings", http.path);
        bindings.preview(null);
        assertEquals("/v1/memories/bindings/preview", http.path);
        bindings.delete("b_1");
        assertEquals("DELETE", http.method);
        assertEquals("/v1/memories/bindings/b_1", http.path);
        bindings.copyToOrg("my-memory");
        assertEquals("POST", http.method);
        assertEquals("/v1/memories/my-memory/copy-to-org", http.path);
    }
}
