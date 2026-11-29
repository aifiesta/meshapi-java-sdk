package com.meshapi.sdk.types.responses;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class McpToolTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serialisesWithTypeAndDefaultApproval() throws Exception {
        McpTool tool = McpTool.builder().serverLabel("docs").build();
        JsonNode json = mapper.readTree(mapper.writeValueAsString(tool));
        assertEquals("mcp", json.get("type").asText());
        assertEquals("docs", json.get("server_label").asText());
        assertEquals("never", json.get("require_approval").asText());
    }

    @Test
    void requiresServerLabel() {
        assertThrows(IllegalStateException.class, () -> McpTool.builder().build());
    }
}
