package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * The value a provider applies to a parameter when the request omits it.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProviderDefault {

    /** Provider name (e.g. {@code "openai"}). */
    @JsonProperty("provider")
    public String provider;

    /** The default value; its JSON type depends on the parameter. */
    @JsonProperty("value")
    public JsonNode value;

    /** Where the value comes from: {@code doc}, {@code admin} or {@code probe}. */
    @JsonProperty("source")
    public String source;

    /** Link to the page that states the value, when there is one. */
    @JsonProperty("source_url")
    public String sourceUrl;
}
