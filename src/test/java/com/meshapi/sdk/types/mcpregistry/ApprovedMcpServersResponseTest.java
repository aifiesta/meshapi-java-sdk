package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApprovedMcpServersResponseTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializesLabelsAndTools() throws Exception {
        String json = "{\"object\":\"list\",\"data\":["
                + "{\"label\":\"github\",\"tools\":[\"search_issues\"],\"extra\":1},"
                + "{\"label\":\"docs\"}]}";

        ApprovedMcpServersResponse response = mapper.readValue(json, ApprovedMcpServersResponse.class);

        assertEquals("list", response.object);
        assertEquals(2, response.data.size());

        ApprovedMcpServer github = response.findByLabel("github");
        assertNotNull(github);
        assertEquals(List.of("search_issues"), github.tools);
        assertTrue(github.allowsTool("search_issues"));
        assertFalse(github.allowsTool("delete_repo"));

        ApprovedMcpServer docs = response.findByLabel("docs");
        assertNotNull(docs);
        assertNull(docs.tools);
        assertTrue(docs.allowsTool("anything"));
    }

    @Test
    void unknownLabelIsNull() throws Exception {
        ApprovedMcpServersResponse response = mapper.readValue("{\"data\":[]}", ApprovedMcpServersResponse.class);
        assertNull(response.findByLabel("github"));
    }
}
