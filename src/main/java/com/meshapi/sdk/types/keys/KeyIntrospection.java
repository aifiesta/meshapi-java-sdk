package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Details about the API key making the request.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /**
     * ISO 8601 time after which the key answers 401, or {@code null} when the key never expires.
     */
    @JsonProperty("expires_at")
    public String expiresAt;
}
