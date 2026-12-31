package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response returned when a connector connection is created.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionCreated {

    /** The connection's label, or {@code null} if not returned. */
    @JsonProperty("label")
    public String label;

    /** The connection's name, or {@code null} if not returned. */
    @JsonProperty("name")
    public String name;
}
