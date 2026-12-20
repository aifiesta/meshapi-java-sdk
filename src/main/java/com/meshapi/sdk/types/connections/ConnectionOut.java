package com.meshapi.sdk.types.connections;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A connection as returned by list and get operations.
 *
 * <p>{@code name} and {@code label} identify the connection in a readable form.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionOut {

    /** Connection id. */
    @JsonProperty("id")
    public String id;

    /** Connection name, or {@code null} if not set. */
    @JsonProperty("name")
    public String name;

    /** Display label, or {@code null} if not set. */
    @JsonProperty("label")
    public String label;
}
