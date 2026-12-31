package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One provider row for a model, as returned by the model providers listing.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider slug serving this row. */
    @JsonProperty("provider")
    public String provider;

    /**
     * Chat parameters this provider supports for the model.
     *
     * <p>{@code null} when the provider's list is not known or not published.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * Returns whether this provider is known to support the given chat parameter.
     *
     * @param parameter the chat parameter name
     * @return {@code true} only when {@link #supportedParameters} is published and contains
     *     {@code parameter}
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && parameter != null && supportedParameters.contains(parameter);
    }
}
