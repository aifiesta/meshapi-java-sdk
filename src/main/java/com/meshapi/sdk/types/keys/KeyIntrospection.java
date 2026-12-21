package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Details about the API key making the request.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /** When the key expires, as returned by the API, or {@code null} if it does not expire or is not returned. */
    @JsonProperty("expires_at")
    public String expiresAt;
}
