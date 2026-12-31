package com.meshapi.sdk.types.mcp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One MCP server or connector that the calling API key may name in a request.
 *
 * <p>Returned as an entry of {@link ApprovedMcpServersResponse} by
 * {@code GET /v1/mcp-registry/approved}. The entry carries the label and the tools
 * the key may use. It never carries the server URL.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServer {

    /** Label to use as the MCP server name in a request. */
    @JsonProperty("label")
    public String label;

    /** Kind of entry, for example a registered server or a connector, when the API reports it. */
    @JsonProperty("type")
    public String type;

    /**
     * Tools the key may call on this server. {@code null} or empty when the approval
     * does not restrict the tool list.
     */
    @JsonProperty("tools")
    public List<String> tools;

    /** Creates an empty instance for deserialisation. */
    public ApprovedMcpServer() {
    }
}
