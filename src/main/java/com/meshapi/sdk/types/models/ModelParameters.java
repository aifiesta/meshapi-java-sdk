package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}: the request parameters a model accepts.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameters {

    /** The model ID the parameters belong to. */
    @JsonProperty("model_id")
    public String modelId;

    /** The parameters the model accepts. */
    @JsonProperty("parameters")
    public List<ModelParameter> parameters;
}
