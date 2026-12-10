package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model entry returned by {@code GET /v1/models}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelOut {

    /** Model id, for example {@code openai/gpt-4o-mini}. */
    @JsonProperty("id")
    public String id;

    /**
     * Request parameters this model supports. May be {@code null} when the
     * catalog does not publish parameter support for the model.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * @param parameter parameter name, for example {@code temperature}
     * @return {@code true} if {@code supportedParameters} lists the parameter
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && supportedParameters.contains(parameter);
    }
}
