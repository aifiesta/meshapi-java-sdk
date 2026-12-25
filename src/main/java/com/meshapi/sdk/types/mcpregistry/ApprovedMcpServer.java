package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One MCP server or connector that the calling key may name in a request.
 *
 * <p>Returned by {@code GET /v1/mcp-registry/approved}. The entry carries the label
 * the key may use and, when the organisation restricted it, the tools it may call.
 * It never carries the server URL.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServer {

    /** Label to use when naming this server or connector in a request. */
    @JsonProperty("label")
    public String label;

    /**
     * Tools the key may call on this server, or {@code null} when no tool list is set
     * and every tool the server offers is allowed.
     */
    @JsonProperty("tools")
    public List<String> tools;

    public ApprovedMcpServer() {
    }

    /**
     * Returns {@code true} when the key may call the given tool on this server.
     *
     * @param toolName tool name to check
     * @return whether the tool is allowed
     */
    public boolean allowsTool(String toolName) {
        return tools == null || tools.contains(toolName);
    }
}
