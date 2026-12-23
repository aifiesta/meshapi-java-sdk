package com.meshapi.sdk.types.mcp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

/**
 * One MCP server or connector the calling key may name in a request.
 *
 * <p>Returned by {@code GET /v1/mcp-registry/approved}. The entry carries the
 * label to use and, when the organisation restricts it, the tools the key may
 * call. It never includes the server URL.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServer {

    /** Label to use when naming this server or connector in a request. */
    public String label;

    /**
     * Tools the key may call on this server. {@code null} when no tool list is
     * set, which means every tool the server offers.
     */
    public List<String> tools;

    public ApprovedMcpServer() {
    }

    /** @return the label to name in a request */
    public String getLabel() {
        return label;
    }

    /** @return the allowed tools, or {@code null} when not restricted */
    public List<String> getTools() {
        return tools;
    }
}
