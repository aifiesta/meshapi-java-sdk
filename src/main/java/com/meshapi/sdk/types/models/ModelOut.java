package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model entry returned by {@code GET /v1/models}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelOut {

    /** Model id, for example {@code openai/gpt-4o-mini}. */
    @JsonProperty("id")
    public String id;

    /** Display name of the model. */
    @JsonProperty("name")
    public String name;

    /** Request parameters the model accepts, or {@code null} when not published. */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /** Providers serving this model. */
    @JsonProperty("providers")
    public List<ModelProviderOut> providers;

    /** Returns the request parameters the model accepts, or {@code null}. */
    public List<String> getSupportedParameters() {
        return supportedParameters;
    }
}
