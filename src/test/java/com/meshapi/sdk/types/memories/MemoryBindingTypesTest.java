package com.meshapi.sdk.types.memories;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MemoryBindingTypesTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void buildsBindingPaths() {
        assertEquals("/v1/memories/bindings", MemoryBindingPaths.bindings());
        assertEquals("/v1/memories/bindings/bind_1", MemoryBindingPaths.binding("bind_1"));
        assertEquals("/v1/memories/bindings/preview", MemoryBindingPaths.preview());
        assertEquals("/v1/memories/my-notes/copy-to-org", MemoryBindingPaths.copyToOrg("my-notes"));
    }

    @Test
    void rejectsBlankIds() {
        assertThrows(IllegalArgumentException.class, () -> MemoryBindingPaths.binding(""));
        assertThrows(IllegalArgumentException.class, () -> MemoryBindingPaths.copyToOrg(null));
    }

    @Test
    void deserializesBinding() throws Exception {
        MemoryBinding b = mapper.readValue("{\"id\":\"bind_1\",\"scope\":\"project\"}", MemoryBinding.class);
        assertEquals("bind_1", b.id);
        assertEquals("project", b.getAdditionalProperties().get("scope"));
    }
}
