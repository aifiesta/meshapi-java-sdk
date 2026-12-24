package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApprovedMcpServersResponseTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesLabelsAndTools() throws Exception {
        String json = "{\"data\":[{\"label\":\"github\",\"tools\":[\"search_issues\",\"get_file\"]},"
                + "{\"label\":\"docs\"}]}";

        ApprovedMcpServersResponse resp = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals(2, resp.data.size());
        assertEquals("github", resp.data.get(0).label);
        assertEquals(List.of("search_issues", "get_file"), resp.data.get(0).tools);
        assertEquals("docs", resp.data.get(1).label);
        assertNull(resp.data.get(1).tools);
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"data\":[{\"label\":\"github\",\"extra\":1}],\"object\":\"list\"}";

        ApprovedMcpServersResponse resp = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals(1, resp.data.size());
        assertEquals("github", resp.data.get(0).label);
    }

    @Test
    void emptyBodyGivesEmptyList() throws Exception {
        ApprovedMcpServersResponse resp = mapper.readValue("{}", ApprovedMcpServersResponse.class);

        assertTrue(resp.data.isEmpty());
    }
}
