package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}: every request parameter of the
 * model's surface.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParametersResponse {

    /** The model ID the reference describes. */
    @JsonProperty("model_id")
    public String modelId;

    /** Whether the parameter reference is published; {@code false} while publishing is off. */
    @JsonProperty("published")
    public Boolean published;

    /** One entry per parameter. */
    @JsonProperty("parameters")
    public List<ModelParameter> parameters;
}
