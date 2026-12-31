package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One provider row for a model, as returned by {@code GET /v1/models/{id}/providers}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider id. */
    @JsonProperty("provider")
    public String provider;

    /**
     * Request parameters this provider supports for the model.
     * Null when the list is not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
