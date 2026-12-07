package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A single usage event.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageEventOut {

    /** Usage event id. */
    @JsonProperty("id")
    public String id;

    /** Model used by the request. */
    @JsonProperty("model")
    public String model;

    /**
     * What made the request, for example {@code openai-sdk-python}.
     * Reads {@code unknown} when the source could not be determined.
     */
    @JsonProperty("source")
    public String source;
}
