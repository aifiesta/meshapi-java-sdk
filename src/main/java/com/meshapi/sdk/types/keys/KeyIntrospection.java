package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * Details about the API key used for the request.
 *
 * <p>{@link #expiresAt} is the time after which the key stops working, or {@code null} if the
 * key never expires.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /** Key id. */
    @JsonProperty("id")
    public String id;

    /** Key display name. */
    @JsonProperty("name")
    public String name;

    /** Scopes granted to the key, or {@code null} if the key is unrestricted. */
    @JsonProperty("scopes")
    public List<String> scopes;

    /** Expiry time of the key, or {@code null} if the key never expires. */
    @JsonProperty("expires_at")
    public OffsetDateTime expiresAt;
}
