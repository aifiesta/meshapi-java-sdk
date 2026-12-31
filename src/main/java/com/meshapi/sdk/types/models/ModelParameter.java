package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/** One parameter entry in {@link ModelParameters}. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Parameter name (e.g. {@code "seed"}). */
    @JsonProperty("name")
    public String name;

    /** Human-readable description. */
    @JsonProperty("description")
    public String description;

    /**
     * Provider support: {@code all}, {@code some}, {@code none}, or {@code unknown}
     * when no provider of the model has a verdict. An {@code unknown} entry names no provider.
     */
    @JsonProperty("support")
    public String support;

    /** Providers that support the parameter. */
    @JsonProperty("providers")
    public List<String> providers;

    /** JSON schema of the parameter's value. */
    @JsonProperty("schema")
    public Map<String, Object> schema;

    /** Endpoint to the value assumed when a request on that endpoint omits the parameter. */
    @JsonProperty("defaults")
    public Map<String, Object> defaults;

    /** Endpoint to the parameter's spelling on that endpoint. */
    @JsonProperty("spellings")
    public Map<String, String> spellings;
}
