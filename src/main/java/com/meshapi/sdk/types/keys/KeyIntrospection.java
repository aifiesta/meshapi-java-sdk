package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Key introspection result describing the calling API key.
 *
 * <p>Unknown fields are ignored so new server fields do not break parsing.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /**
     * When the key expires, as an ISO 8601 timestamp. {@code null} means the key
     * never expires. After this time the key is refused with 401.
     */
    @JsonProperty("expires_at")
    public String expiresAt;

    /** @return {@code true} if the key has an expiry set. */
    public boolean hasExpiry() {
        return expiresAt != null;
    }
}
