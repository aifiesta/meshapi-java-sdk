package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}: the request parameters a model supports.
 *
 * <p>{@link #parameters} is kept as a raw JSON node so it reads whether the server sends a list or
 * an object. Any other top-level fields are collected in {@link #extra}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameters {

    /** The model ID, e.g. {@code "openai/gpt-4o-mini"}. */
    @JsonProperty("model_id")
    public String modelId;

    /** The model's parameter entries, as returned by the server. */
    @JsonProperty("parameters")
    public JsonNode parameters;

    /** Any other top-level fields in the response. */
    public final Map<String, Object> extra = new LinkedHashMap<>();

    @JsonAnySetter
    void putExtra(String key, Object value) {
        extra.put(key, value);
    }
}
