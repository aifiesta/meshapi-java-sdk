package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A single usage event row.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageEventOut {

    /** Usage event id. */
    @JsonProperty("id")
    public String id;

    /** Model id the request was made against. */
    @JsonProperty("model")
    public String model;

    /**
     * What made the request, for example an SDK signature or a key label.
     * Reads {@code unknown} when the source could not be determined.
     *
     * @since spec v1.0.457
     */
    @JsonProperty("source")
    public String source;
}
