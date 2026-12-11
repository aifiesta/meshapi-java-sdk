package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParametersResponse {

    /** The model ID the parameters belong to. */
    @JsonProperty("model_id")
    public String modelId;

    /** Whether parameter support data is published for this deployment. */
    @JsonProperty("published")
    public Boolean published;

    /** Every parameter of the model's surface. */
    @JsonProperty("parameters")
    public List<ModelParameter> parameters;
}
