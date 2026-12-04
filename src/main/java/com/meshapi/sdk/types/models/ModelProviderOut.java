package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A provider row for a model, as returned by the model providers listing.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider name. */
    @JsonProperty("provider")
    public String provider;

    /**
     * Request parameters this provider supports for the model.
     *
     * <p>{@code null} when the list is not published for this provider.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
