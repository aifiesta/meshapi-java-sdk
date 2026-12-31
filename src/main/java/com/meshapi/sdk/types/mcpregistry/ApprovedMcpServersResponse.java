package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response of {@code GET /v1/mcp-registry/approved}: the MCP servers and connectors the calling
 * key may use, with their labels and allowed tools.
 *
 * <p>A request that names an MCP server or connector outside this list is refused with a
 * {@code 403} {@code mcp_server_not_approved} error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServersResponse {

    /** Approved servers and connectors. */
    @JsonProperty("data")
    public List<ApprovedMcpServer> data;
}
