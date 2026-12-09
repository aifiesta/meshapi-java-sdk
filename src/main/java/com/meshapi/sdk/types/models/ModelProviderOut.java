package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A provider offering for a model.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider slug. */
    @JsonProperty("provider")
    public String provider;

    /** Request parameters this provider accepts for the model, or {@code null} when not published. */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /** Returns the request parameters this provider accepts, or {@code null}. */
    public List<String> getSupportedParameters() {
        return supportedParameters;
    }
}
