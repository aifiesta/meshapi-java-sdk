package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A connector connection as returned by the API.
 *
 * <p>Unknown fields are ignored, so new server fields do not break deserialisation.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionOut {

    /**
     * Optional name of the connection. {@code null} when the connection has no name.
     */
    @JsonProperty("name")
    public String name;

    /**
     * Label that identifies this connection. {@code null} when the server does not return one.
     */
    @JsonProperty("label")
    public String label;
}
