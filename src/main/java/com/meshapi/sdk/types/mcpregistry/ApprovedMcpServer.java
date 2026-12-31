package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One MCP server or connector that the calling API key may name in a request.
 *
 * <p>Returned by {@code GET /v1/mcp-registry/approved}. The entry carries the label and the
 * tools the key may use. It never carries the server URL.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServer {

    /** Label to use when naming this server or connector in a request. */
    @JsonProperty("label")
    public String label;

    /**
     * Tools the key may call on this server. {@code null} when the registry sets no tool list
     * for the server.
     */
    @JsonProperty("tools")
    public List<String> tools;

    /** Creates an empty instance for deserialisation. */
    public ApprovedMcpServer() {
    }
}
