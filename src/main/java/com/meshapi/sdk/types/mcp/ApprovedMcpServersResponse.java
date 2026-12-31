package com.meshapi.sdk.types.mcp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response of {@code GET /v1/mcp-registry/approved}.
 *
 * <p>Lists the MCP servers and connectors the calling API key may name, with the
 * tools allowed on each. A request that names any other MCP server is refused with
 * a {@code 403} {@code mcp_server_not_approved} error.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServersResponse {

    /** Object type reported by the API, typically {@code "list"}. */
    @JsonProperty("object")
    public String object;

    /** Approved servers and connectors for the calling key. */
    @JsonProperty("data")
    public List<ApprovedMcpServer> data;

    /** Creates an empty instance for deserialisation. */
    public ApprovedMcpServersResponse() {
    }
}
