package com.meshapi.sdk.types.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ApprovedMcpServersResponseTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserialisesLabelsAndTools() throws Exception {
        String json = "{\"object\":\"list\",\"data\":["
                + "{\"label\":\"github\",\"type\":\"connector\",\"tools\":[\"search_issues\",\"get_file\"]},"
                + "{\"label\":\"docs\",\"type\":\"server\"}]}";

        ApprovedMcpServersResponse resp = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals("list", resp.object);
        assertEquals(2, resp.data.size());
        assertEquals("github", resp.data.get(0).label);
        assertEquals("connector", resp.data.get(0).type);
        assertEquals(2, resp.data.get(0).tools.size());
        assertEquals("search_issues", resp.data.get(0).tools.get(0));
        assertEquals("docs", resp.data.get(1).label);
        assertNull(resp.data.get(1).tools);
    }

    @Test
    void ignoresUnknownFields() throws Exception {
        String json = "{\"data\":[{\"label\":\"x\",\"future_field\":true}],\"extra\":1}";

        ApprovedMcpServersResponse resp = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals(1, resp.data.size());
        assertEquals("x", resp.data.get(0).label);
    }
}
