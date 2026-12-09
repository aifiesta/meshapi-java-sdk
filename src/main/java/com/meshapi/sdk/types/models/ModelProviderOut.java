package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A provider offering of a model.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider slug. */
    @JsonProperty("provider")
    public String provider;

    /**
     * Request parameters this provider supports for the model. {@code null} when
     * not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;
}
