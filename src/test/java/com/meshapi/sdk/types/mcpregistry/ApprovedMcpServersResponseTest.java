package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApprovedMcpServersResponseTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserialisesLabelsAndTools() throws Exception {
        String json = "{\"object\":\"list\",\"data\":["
                + "{\"label\":\"github\",\"tools\":[\"search_issues\",\"get_issue\"]},"
                + "{\"label\":\"docs\"}"
                + "],\"extra\":true}";

        ApprovedMcpServersResponse resp = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals("list", resp.object);
        assertEquals(2, resp.data.size());
        assertEquals("github", resp.data.get(0).label);
        assertEquals(List.of("search_issues", "get_issue"), resp.data.get(0).tools);
        assertNull(resp.data.get(1).tools);
        assertEquals(List.of("github", "docs"), resp.labels());
    }

    @Test
    void isApprovedChecksLabels() throws Exception {
        ApprovedMcpServersResponse resp = mapper.readValue(
                "{\"data\":[{\"label\":\"github\"}]}", ApprovedMcpServersResponse.class);

        assertTrue(resp.isApproved("github"));
        assertFalse(resp.isApproved("slack"));
        assertFalse(resp.isApproved(null));
    }

    @Test
    void emptyBodyYieldsEmptyList() throws Exception {
        ApprovedMcpServersResponse resp = mapper.readValue("{}", ApprovedMcpServersResponse.class);

        assertTrue(resp.data.isEmpty());
        assertTrue(resp.labels().isEmpty());
    }
}
