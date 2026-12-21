package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A connector connection as returned by the connections list and status endpoints.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionOut {

    /**
     * The {@code server_label} that routes a request to this connection,
     * for example {@code gmail-support} for a company account named {@code support}.
     */
    @JsonProperty("label")
    public String label;

    /** The account name of this connection, or {@code null} for the default account. */
    @JsonProperty("name")
    public String name;
}
