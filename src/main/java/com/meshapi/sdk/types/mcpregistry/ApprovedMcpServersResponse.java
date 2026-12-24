package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * Response of {@code GET /v1/mcp-registry/approved}.
 *
 * <p>Lists the MCP servers and connectors the calling key may name, with their labels and
 * allowed tools. A server or connector not listed here is refused with a {@code 403}
 * {@code mcp_server_not_approved} error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServersResponse {

    /** Approved servers and connectors for the calling key. */
    @JsonProperty("data")
    @JsonAlias({"servers", "approved"})
    public List<ApprovedMcpServer> data = new ArrayList<>();

    /** Creates an empty instance for Jackson. */
    public ApprovedMcpServersResponse() {
    }
}
