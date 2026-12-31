package com.meshapi.sdk.types.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ApprovedMcpServersResponseTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesLabelsAndTools() throws Exception {
        String json = "{\"data\":["
                + "{\"label\":\"github\",\"tools\":[\"search_issues\",\"get_issue\"]},"
                + "{\"label\":\"docs\"}"
                + "]}";

        ApprovedMcpServersResponse resp = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals(2, resp.getData().size());
        assertEquals("github", resp.getData().get(0).getLabel());
        assertEquals(List.of("search_issues", "get_issue"), resp.getData().get(0).getTools());
        assertEquals("docs", resp.getData().get(1).getLabel());
        assertNull(resp.getData().get(1).getTools());
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"object\":\"list\",\"data\":[{\"label\":\"x\",\"extra\":1}]}";

        ApprovedMcpServersResponse resp = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals("x", resp.getData().get(0).getLabel());
    }
}
