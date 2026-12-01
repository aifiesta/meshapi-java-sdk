package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model entry returned by {@code GET /v1/models} and the single-model lookup.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelOut {

    /** Model id, for example {@code openai/gpt-4o-mini}. */
    @JsonProperty("id")
    public String id;

    /**
     * Chat parameters supported by every active provider of this model.
     *
     * <p>{@code null} when the list is not known: while any provider's list is incomplete,
     * for non-text models, or when the server does not publish the list.
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * Returns whether the model is known to support the given chat parameter on every
     * active provider.
     *
     * @param parameter the chat parameter name, for example {@code temperature}
     * @return {@code true} only when {@link #supportedParameters} is published and contains
     *     {@code parameter}; {@code false} when it is absent or unknown
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && parameter != null && supportedParameters.contains(parameter);
    }
}
