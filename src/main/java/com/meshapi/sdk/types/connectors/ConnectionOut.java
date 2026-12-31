package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A connector connection as returned by the API.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionOut {

    /** The connection's label, or {@code null} if not returned. */
    @JsonProperty("label")
    public String label;

    /** The connection's name, or {@code null} if not returned. */
    @JsonProperty("name")
    public String name;
}
