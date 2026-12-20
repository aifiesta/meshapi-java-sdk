package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Details about the API key used for the request.
 *
 * <p>Unknown fields are ignored, so new server fields do not break deserialisation.</p>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /**
     * When the key expires, as an ISO-8601 timestamp string.
     * {@code null} means the key never expires.
     */
    @JsonProperty("expires_at")
    public String expiresAt;
}
