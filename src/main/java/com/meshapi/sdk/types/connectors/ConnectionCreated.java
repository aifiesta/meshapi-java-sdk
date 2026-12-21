package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response from {@code POST /v1/connectors/{toolkit}/connections}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionCreated {

    /** Connection id. */
    @JsonProperty("id")
    public String id;

    /** Toolkit (app) the connection belongs to. */
    @JsonProperty("toolkit")
    public String toolkit;

    /** Connection status, for example {@code initiated}. */
    @JsonProperty("status")
    public String status;

    /** URL the account owner visits to sign in, when one is required. */
    @JsonProperty("redirect_url")
    public String redirectUrl;

    /** Account name given when the connection was created, or {@code null}. */
    @JsonProperty("name")
    public String name;

    /** MCP server label that selects this connection in a request, or {@code null}. */
    @JsonProperty("label")
    public String label;
}
