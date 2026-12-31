package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model entry from {@code GET /v1/models}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelOut {

    /** Model id, for example {@code openai/gpt-4o-mini}. */
    @JsonProperty("id")
    public String id;

    /** Display name. */
    @JsonProperty("name")
    public String name;

    /**
     * Request parameters supported on every active provider of this model.
     * Null while any provider's list is incomplete or the list is not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
