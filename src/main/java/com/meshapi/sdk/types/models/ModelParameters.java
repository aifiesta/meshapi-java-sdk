package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}.
 *
 * <p>The names whose {@link ModelParameter#support} is {@code all} equal the model's
 * {@code supported_parameters}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameters {

    /** The model ID the parameters belong to, when the response carries it. */
    @JsonProperty("model_id")
    public String modelId;

    /** Whether the parameter reference is published; {@code false} while publishing is off. */
    @JsonProperty("published")
    public Boolean published;

    /** Every parameter of the model's surface. */
    @JsonProperty("parameters")
    public List<ModelParameter> parameters;
}
