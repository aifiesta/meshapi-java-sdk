package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

/**
 * Details about the API key used for a request.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /**
     * When the key expires, or {@code null} if the key never expires.
     * After this time the key is refused with a 401.
     */
    @JsonProperty("expires_at")
    public OffsetDateTime expiresAt;

    /** @return {@code true} when the key has an expiry time set. */
    public boolean hasExpiry() {
        return expiresAt != null;
    }
}
