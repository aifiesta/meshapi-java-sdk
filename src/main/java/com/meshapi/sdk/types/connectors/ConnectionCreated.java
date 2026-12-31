package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Returned when a connector connection is created.
 *
 * <p>{@code name} is the account name given at creation, and {@code label} is the
 * server label a request uses to run on that account.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionCreated {

    /** Server label for this connection, or {@code null}. */
    @JsonProperty("label")
    public String label;

    /** Account name given at creation, or {@code null}. */
    @JsonProperty("name")
    public String name;
}
