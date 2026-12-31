package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A provider row for a model, as returned by the model {@code /providers} listing.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelProviderOut {

    /** Provider name. */
    @JsonProperty("provider")
    public String provider;

    /** Model id this row belongs to. */
    @JsonProperty("model_id")
    public String modelId;

    /**
     * Request parameters this provider forwards for the model.
     *
     * <p>{@code null} when the list is not published for this provider.</p>
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * Returns whether the given parameter is listed in {@link #supportedParameters}.
     *
     * @param parameter the request field name
     * @return {@code true} if listed, {@code false} if not listed or the list is unknown
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && supportedParameters.contains(parameter);
    }
}
