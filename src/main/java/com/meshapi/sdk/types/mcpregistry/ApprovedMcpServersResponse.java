package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * Response of {@code GET /v1/mcp-registry/approved}: the MCP servers and connectors
 * the calling key may name, with their labels and allowed tools.
 *
 * <p>A request that names any other MCP server answers {@code 403}
 * {@code mcp_server_not_approved}.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServersResponse {

    /** Object type, when the API sets it. */
    @JsonProperty("object")
    public String object;

    /** Approved servers and connectors. */
    @JsonProperty("data")
    public List<ApprovedMcpServer> data = new ArrayList<>();

    public ApprovedMcpServersResponse() {
    }

    /**
     * Finds an approved entry by label.
     *
     * @param label label to look up
     * @return the entry, or {@code null} when the key may not name it
     */
    public ApprovedMcpServer findByLabel(String label) {
        if (data == null || label == null) {
            return null;
        }
        for (ApprovedMcpServer server : data) {
            if (label.equals(server.label)) {
                return server;
            }
        }
        return null;
    }
}
