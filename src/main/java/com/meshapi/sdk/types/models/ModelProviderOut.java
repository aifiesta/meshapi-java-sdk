package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A provider offering for a model, as listed in the model catalog.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider slug. */
    @JsonProperty("provider")
    public String provider;

    /**
     * Request parameters this provider accepts for the model, or {@code null} when not published.
     *
     * @since spec v1.0.457
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * Returns {@code true} when this provider publishes support for the given parameter.
     *
     * @param name parameter name
     * @return whether {@link #supportedParameters} contains {@code name}
     */
    public boolean supportsParameter(String name) {
        return supportedParameters != null && supportedParameters.contains(name);
    }
}
