package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

/**
 * One parameter in a {@link ModelParameters} response.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Every provider of the model supports the parameter. */
    public static final String SUPPORT_ALL = "all";
    /** Some providers of the model support the parameter. */
    public static final String SUPPORT_SOME = "some";
    /** No provider of the model supports the parameter. */
    public static final String SUPPORT_NONE = "none";
    /** No provider of the model has a verdict for the parameter; no provider is named. */
    public static final String SUPPORT_UNKNOWN = "unknown";

    /** Parameter name (e.g. {@code "temperature"}). */
    @JsonProperty("name")
    public String name;

    /** Human-readable description. */
    @JsonProperty("description")
    public String description;

    /** JSON schema of the accepted value, kept as a raw tree. */
    @JsonProperty("schema")
    public JsonNode schema;

    /** Endpoint to the value the API assumes when a request omits the parameter. */
    @JsonProperty("defaults")
    public Map<String, Object> defaults;

    /** How each endpoint spells the parameter, kept as a raw tree. */
    @JsonProperty("spellings")
    public JsonNode spellings;

    /** One of {@link #SUPPORT_ALL}, {@link #SUPPORT_SOME}, {@link #SUPPORT_NONE}, {@link #SUPPORT_UNKNOWN}. */
    @JsonProperty("support")
    public String support;

    /** Providers that support the parameter; empty when {@code support} is {@code unknown}. */
    @JsonProperty("providers")
    public List<String> providers;

    /** Returns {@code true} when every provider of the model supports this parameter. */
    public boolean isSupportedEverywhere() {
        return SUPPORT_ALL.equals(support);
    }
}
