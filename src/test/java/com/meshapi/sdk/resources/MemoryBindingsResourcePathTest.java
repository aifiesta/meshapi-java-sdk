package com.meshapi.sdk.resources;

import com.meshapi.sdk.types.memories.MemoryBindingRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class MemoryBindingsResourcePathTest {

    private RecordingExecutor executor;
    private MemoryBindingsResource bindings;

    @BeforeEach
    void setUp() {
        executor = new RecordingExecutor();
        bindings = new MemoryBindingsResource(executor);
    }

    @Test
    void listAndCreate() {
        bindings.list();
        assertEquals("GET", executor.method);
        assertEquals("/v1/memories/bindings", executor.path);

        MemoryBindingRequest request = MemoryBindingRequest.builder().build();
        bindings.create(request);
        assertEquals("POST", executor.method);
        assertEquals("/v1/memories/bindings", executor.path);
        assertSame(request, executor.body);
    }

    @Test
    void previewAndDelete() {
        bindings.preview(MemoryBindingRequest.builder().build());
        assertEquals("POST", executor.method);
        assertEquals("/v1/memories/bindings/preview", executor.path);

        bindings.delete("bind_1");
        assertEquals("DELETE", executor.method);
        assertEquals("/v1/memories/bindings/bind_1", executor.path);
    }

    @Test
    void copyToOrg() {
        bindings.copyToOrg("my-memory");
        assertEquals("POST", executor.method);
        assertEquals("/v1/memories/my-memory/copy-to-org", executor.path);
    }
}
