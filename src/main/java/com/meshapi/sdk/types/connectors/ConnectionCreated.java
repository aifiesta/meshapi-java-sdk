package com.meshapi.sdk.types.connectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response returned when a connector connection is created via
 * {@code POST /v1/connectors/{toolkit}/connections}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConnectionCreated {

    /** Connection id. */
    @JsonProperty("id")
    public String id;

    /** Connector toolkit, for example {@code gmail}. */
    @JsonProperty("toolkit")
    public String toolkit;

    /** Connection status. */
    @JsonProperty("status")
    public String status;

    /** URL the account owner opens to finish signing in, when one is needed. */
    @JsonProperty("redirect_url")
    public String redirectUrl;

    /** Name of the account, or {@code null} for the default account. */
    @JsonProperty("name")
    public String name;

    /** Tool server label that selects this account in a request, for example {@code gmail-support}. */
    @JsonProperty("label")
    public String label;
}
