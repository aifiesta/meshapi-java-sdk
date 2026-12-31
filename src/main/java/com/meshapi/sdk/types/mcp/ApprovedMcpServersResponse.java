package com.meshapi.sdk.types.mcp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * Response of {@code GET /v1/mcp-registry/approved}.
 *
 * <p>Lists the MCP servers and connectors the calling key may name. A request
 * that names any other server is refused with {@code 403}
 * {@code mcp_server_not_approved}.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServersResponse {

    /** Approved servers and connectors for the calling key. */
    public List<ApprovedMcpServer> data;

    public ApprovedMcpServersResponse() {
    }

    /** @return the approved servers and connectors */
    public List<ApprovedMcpServer> getData() {
        return data;
    }
}
