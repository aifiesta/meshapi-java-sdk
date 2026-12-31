package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

/** A single request parameter in a model's parameter reference. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Every provider of the model supports the parameter. */
    public static final String SUPPORT_ALL = "all";
    /** Some providers of the model support the parameter. */
    public static final String SUPPORT_SOME = "some";
    /** No provider of the model supports the parameter. */
    public static final String SUPPORT_NONE = "none";
    /** No provider of the model has a verdict for the parameter. */
    public static final String SUPPORT_UNKNOWN = "unknown";

    /** Parameter name (e.g. {@code "seed"}). */
    @JsonProperty("name")
    public String name;

    /** Human-readable description. */
    @JsonProperty("description")
    public String description;

    /** One of {@code all}, {@code some}, {@code none}, {@code unknown}. */
    @JsonProperty("support")
    public String support;

    /** Providers that support the parameter; empty when {@code support} is {@code unknown}. */
    @JsonProperty("providers")
    public List<String> providers;

    /** JSON schema of the parameter's value. */
    @JsonProperty("schema")
    public JsonNode schema;

    /** Endpoint to the value assumed when a request omits the parameter. */
    @JsonProperty("defaults")
    public Map<String, JsonNode> defaults;

    /** Endpoint to the parameter's spelling on that endpoint. */
    @JsonProperty("spellings")
    public Map<String, String> spellings;
}
