package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A connector connection, as returned by the connection list and status reads.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionOut {

    /** Connection id. */
    @JsonProperty("id")
    public String id;

    /** Toolkit (app) the connection belongs to. */
    @JsonProperty("toolkit")
    public String toolkit;

    /** Connection status, for example {@code initiated} or {@code active}. */
    @JsonProperty("status")
    public String status;

    /** Account name given when the connection was created, or {@code null}. */
    @JsonProperty("name")
    public String name;

    /** MCP server label that selects this connection in a request, or {@code null}. */
    @JsonProperty("label")
    public String label;

    /** Creation time (ISO 8601). */
    @JsonProperty("created_at")
    public String createdAt;
}
