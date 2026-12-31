package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameters {

    /** The model ID the parameters describe. */
    @JsonProperty("model_id")
    public String modelId;

    /** Whether the parameter reference is published; {@code false} while publishing is off. */
    public Boolean published;

    /** Every parameter of the model's surface. */
    public List<ModelParameter> parameters;
}
