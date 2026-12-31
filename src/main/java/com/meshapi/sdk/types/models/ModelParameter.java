package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * One request parameter in {@link ModelParametersResponse}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Parameter name, e.g. {@code "seed"}. */
    @JsonProperty("name")
    public String name;

    /** Human-readable description. */
    @JsonProperty("description")
    public String description;

    /**
     * Provider support: {@code all}, {@code some}, {@code none}, or {@code unknown} when no
     * provider of the model has a verdict. Names with {@code all} match the model's
     * {@code supported_parameters}.
     */
    @JsonProperty("support")
    public String support;

    /** Providers that support the parameter; empty when {@code support} is {@code unknown}. */
    @JsonProperty("providers")
    public List<String> providers;

    /** Value assumed per endpoint when the request omits the parameter. */
    @JsonProperty("defaults")
    public Map<String, Object> defaults;

    /** Fields this SDK version does not model yet (value schema, endpoint spellings, ...). */
    public final Map<String, Object> additionalProperties = new LinkedHashMap<>();

    @JsonAnySetter
    void setAdditionalProperty(String key, Object value) {
        additionalProperties.put(key, value);
    }
}
