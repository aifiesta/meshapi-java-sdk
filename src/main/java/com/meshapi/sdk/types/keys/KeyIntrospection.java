package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Details about the API key used for the request.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /** Key id. */
    @JsonProperty("id")
    public String id;

    /** Key display name. */
    @JsonProperty("name")
    public String name;

    /**
     * When the key expires, as an ISO 8601 timestamp, or {@code null} if it does not expire.
     */
    @JsonProperty("expires_at")
    public String expiresAt;
}
