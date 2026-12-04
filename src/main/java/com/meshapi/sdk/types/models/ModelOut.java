package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model entry returned by {@code GET /v1/models} and the single-model lookup.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelOut {

    /** The model id, for example {@code openai/gpt-4o-mini}. */
    @JsonProperty("id")
    public String id;

    /**
     * Request parameters supported by every active provider of this model.
     * {@code null} while any provider's list is incomplete or when the list is not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
