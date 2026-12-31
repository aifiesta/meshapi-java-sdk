package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One provider row for a model, as returned by {@code GET /v1/models/{id}/providers}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider slug. */
    @JsonProperty("provider")
    public String provider;

    /** Model id served by this provider. */
    @JsonProperty("model")
    public String model;

    /**
     * Request parameters this provider supports for the model.
     * {@code null} when the list is not known or not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
