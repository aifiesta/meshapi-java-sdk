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

    /**
     * Request parameters the model accepts across its providers.
     * May be {@code null} when the list is not known for every provider.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /** Per-provider offerings for this model, when present. */
    @JsonProperty("providers")
    public List<ModelProviderOut> providers;
}
