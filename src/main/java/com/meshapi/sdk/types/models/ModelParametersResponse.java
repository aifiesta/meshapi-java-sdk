package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}: every request parameter of the
 * model's surface.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParametersResponse {

    /** The model the parameters belong to. */
    @JsonProperty("model_id")
    public String modelId;

    /** {@code false} while the parameter reference is not yet published. */
    @JsonProperty("published")
    public Boolean published;

    /** One entry per parameter. */
    @JsonProperty("parameters")
    public List<ModelParameter> parameters;

    /** Fields this SDK version does not model yet. */
    public final Map<String, Object> additionalProperties = new LinkedHashMap<>();

    @JsonAnySetter
    void setAdditionalProperty(String key, Object value) {
        additionalProperties.put(key, value);
    }
}
