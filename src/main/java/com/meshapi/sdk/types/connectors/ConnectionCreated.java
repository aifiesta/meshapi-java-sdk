package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response returned after a connector connection is created.
 *
 * <p>Unknown fields are ignored, so new server fields do not break deserialisation.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionCreated {

    /**
     * Optional name of the connection, as sent when it was created.
     * {@code null} when the connection has no name.
     */
    @JsonProperty("name")
    public String name;

    /**
     * Label that identifies this connection, for example when selecting it by label in a request.
     * {@code null} when the server does not return one.
     */
    @JsonProperty("label")
    public String label;
}
