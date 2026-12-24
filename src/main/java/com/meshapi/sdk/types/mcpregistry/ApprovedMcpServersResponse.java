package com.meshapi.sdk.types.mcpregistry;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * Response of {@code GET /v1/mcp-registry/approved}: the MCP servers and connectors the calling
 * key may name, with the tools it may use on each.
 *
 * <p>A request that names a server outside this list is refused with a {@code 403}
 * {@code mcp_server_not_approved} error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprovedMcpServersResponse {

    /** Object type, when the API returns one. */
    @JsonProperty("object")
    public String object;

    /** Approved servers and connectors. Never {@code null} after deserialisation of an empty body. */
    @JsonProperty("data")
    public List<ApprovedMcpServer> data = new ArrayList<>();

    /** Creates an empty instance for deserialisation. */
    public ApprovedMcpServersResponse() {
    }

    /**
     * Returns the labels of every approved server.
     *
     * @return labels in the order the API returned them
     */
    public List<String> labels() {
        List<String> out = new ArrayList<>();
        if (data != null) {
            for (ApprovedMcpServer s : data) {
                if (s != null && s.label != null) {
                    out.add(s.label);
                }
            }
        }
        return out;
    }

    /**
     * Reports whether a label is approved for the calling key.
     *
     * @param label server or connector label
     * @return {@code true} when the label is in the approved list
     */
    public boolean isApproved(String label) {
        return label != null && labels().contains(label);
    }
}
