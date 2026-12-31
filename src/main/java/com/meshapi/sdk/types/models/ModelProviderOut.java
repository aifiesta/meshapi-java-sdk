package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A single provider offering for a model.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider slug. */
    @JsonProperty("provider")
    public String provider;

    /**
     * Request parameters this provider accepts for the model.
     * May be {@code null} when the list is not known.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
