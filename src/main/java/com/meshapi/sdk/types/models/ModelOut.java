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
     * Request parameters this model accepts, or {@code null} when not published.
     *
     * @since spec v1.0.457
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /** Providers serving this model. */
    @JsonProperty("providers")
    public List<ModelProviderOut> providers;

    /**
     * Returns {@code true} when the model publishes support for the given parameter.
     *
     * @param name parameter name, for example {@code temperature}
     * @return whether {@link #supportedParameters} contains {@code name}
     */
    public boolean supportsParameter(String name) {
        return supportedParameters != null && supportedParameters.contains(name);
    }
}
