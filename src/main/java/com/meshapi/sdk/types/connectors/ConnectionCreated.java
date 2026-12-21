package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response from {@code POST /v1/connectors/{toolkit}/connections}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionCreated {

    /**
     * The {@code server_label} to use for this connection in requests,
     * for example {@code gmail-support} for a company account named {@code support}.
     */
    @JsonProperty("label")
    public String label;

    /** The account name given when the connection was created, or {@code null} for the default account. */
    @JsonProperty("name")
    public String name;
}
