package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model entry returned by {@code GET /v1/models} and the single-model endpoints.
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
     * {@code null} when the list is not known or not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
