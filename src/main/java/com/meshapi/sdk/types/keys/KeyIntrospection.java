package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

/**
 * Details about the API key making the request.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /**
     * When the key expires, or {@code null} when it never expires.
     * Past this time the key is refused with 401.
     */
    @JsonProperty("expires_at")
    public OffsetDateTime expiresAt;
}
