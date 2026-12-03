package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model as returned by {@code GET /v1/models}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelOut {

    /** Model id, for example {@code openai/gpt-4o-mini}. */
    @JsonProperty("id")
    public String id;

    /** Object type, always {@code model}. */
    @JsonProperty("object")
    public String object;

    /** Human-readable model name. */
    @JsonProperty("name")
    public String name;

    /** Model description. */
    @JsonProperty("description")
    public String description;

    /** Maximum context length in tokens. */
    @JsonProperty("context_length")
    public Integer contextLength;

    /**
     * Request parameters supported by every active provider of this model.
     * {@code null} when the list is not known or not published for this model.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * Returns whether this model lists {@code parameter} as supported.
     * Returns {@code false} when {@link #supportedParameters} is {@code null}.
     *
     * @param parameter request parameter name, for example {@code temperature}
     * @return {@code true} if the parameter is listed
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && supportedParameters.contains(parameter);
    }
}
