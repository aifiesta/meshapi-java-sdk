package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One provider row for a model, as returned by the model providers listing.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** The provider name. */
    @JsonProperty("provider")
    public String provider;

    /**
     * Request parameters this provider supports for the model.
     * {@code null} when the list is not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
