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

    /** Display name. */
    @JsonProperty("name")
    public String name;

    /**
     * Request parameters this model accepts. {@code null} when the catalog
     * does not publish the list for this model.
     *
     * @since spec v1.0.460
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /** Providers that serve this model. */
    @JsonProperty("providers")
    public List<ModelProviderOut> providers;

    /**
     * @param parameter request parameter name, for example {@code temperature}
     * @return {@code true} if the model lists the parameter as supported
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && supportedParameters.contains(parameter);
    }
}
