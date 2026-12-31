package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * Details about the API key used to make a request.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /** Key id. */
    @JsonProperty("id")
    public String id;

    /** Human-readable key name. */
    @JsonProperty("name")
    public String name;

    /** Scopes granted to the key, or {@code null} when the key is unscoped. */
    @JsonProperty("scopes")
    public List<String> scopes;

    /**
     * When the key expires, as an ISO 8601 timestamp. {@code null} means the key never expires.
     * After this time the key is refused with 401.
     */
    @JsonProperty("expires_at")
    public String expiresAt;

    /**
     * Parses {@link #expiresAt}.
     *
     * @return the expiry time, or {@code null} if the key never expires
     */
    public OffsetDateTime expiresAtTime() {
        return expiresAt == null ? null : OffsetDateTime.parse(expiresAt);
    }

    /**
     * Returns whether the key has expired as of {@code now}.
     *
     * @param now the reference time
     * @return {@code true} if an expiry is set and is not after {@code now}
     */
    public boolean isExpired(OffsetDateTime now) {
        OffsetDateTime t = expiresAtTime();
        return t != null && !t.isAfter(now);
    }
}
