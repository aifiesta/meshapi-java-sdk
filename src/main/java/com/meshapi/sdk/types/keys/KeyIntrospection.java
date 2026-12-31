package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

/**
 * Details about the API key making the request.
 *
 * <p>{@code expiresAt} is the time the key stops working, or {@code null} if it never expires.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /** Key id. */
    @JsonProperty("id")
    public String id;

    /** Expiry time, or {@code null} when the key does not expire. */
    @JsonProperty("expires_at")
    public OffsetDateTime expiresAt;
}
