package com.meshapi.sdk.types.keys;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Details about the API key used for the request. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyIntrospection {

    /** Key id. */
    @JsonProperty("id")
    public String id;

    /** Key name. */
    @JsonProperty("name")
    public String name;

    /** Scopes granted to the key; {@code null} means unrestricted. */
    @JsonProperty("scopes")
    public List<String> scopes;

    /**
     * Time the key expires, as an ISO 8601 timestamp, or {@code null} if it never expires.
     * After this time requests with the key return 401.
     */
    @JsonProperty("expires_at")
    public String expiresAt;
}
