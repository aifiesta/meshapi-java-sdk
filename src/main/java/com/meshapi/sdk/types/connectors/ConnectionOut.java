package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A connector connection as returned by the API.
 *
 * <p>{@code name} is the account name, and {@code label} is the server label a
 * request uses to run on that account.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionOut {

    /** Server label for this connection, or {@code null}. */
    @JsonProperty("label")
    public String label;

    /** Account name, or {@code null}. */
    @JsonProperty("name")
    public String name;
}
