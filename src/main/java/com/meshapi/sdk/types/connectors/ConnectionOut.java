package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/** A connector connection as returned by the connections list. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionOut {

    /** Connection id. */
    @JsonProperty("id")
    public String id;

    /** Connector toolkit, for example {@code gmail}. */
    @JsonProperty("toolkit")
    public String toolkit;

    /** Connection status. */
    @JsonProperty("status")
    public String status;

    /** Creation time as an ISO 8601 timestamp. */
    @JsonProperty("created_at")
    public String createdAt;

    /** Name of the account, or {@code null} for the default account. */
    @JsonProperty("name")
    public String name;

    /** Tool server label that selects this account in a request, for example {@code gmail-support}. */
    @JsonProperty("label")
    public String label;
}
