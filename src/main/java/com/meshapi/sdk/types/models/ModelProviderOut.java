package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A provider offering for a model in the model catalog.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /**
     * Request parameters this provider offering supports. May be {@code null}
     * when parameter support is not published for the offering.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * @param parameter parameter name, for example {@code reasoning_effort}
     * @return {@code true} if {@code supportedParameters} lists the parameter
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && supportedParameters.contains(parameter);
    }
}
