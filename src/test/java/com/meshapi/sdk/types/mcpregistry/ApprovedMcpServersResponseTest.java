package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ApprovedMcpServersResponseTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesLabelsAndTools() throws Exception {
        String json = "{\"data\":[{\"label\":\"github\",\"tools\":[\"search_issues\",\"get_issue\"]},"
                + "{\"label\":\"docs\"}]}";

        ApprovedMcpServersResponse response = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertNotNull(response.data);
        assertEquals(2, response.data.size());
        assertEquals("github", response.data.get(0).label);
        assertEquals(2, response.data.get(0).tools.size());
        assertEquals("search_issues", response.data.get(0).tools.get(0));
        assertEquals("docs", response.data.get(1).label);
        assertNull(response.data.get(1).tools);
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"object\":\"list\",\"data\":[{\"label\":\"github\",\"extra\":1}]}";

        ApprovedMcpServersResponse response = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals(1, response.data.size());
        assertEquals("github", response.data.get(0).label);
    }
}
