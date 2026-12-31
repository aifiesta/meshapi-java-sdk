package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * A single parameter entry returned by GET /v1/models/{model_id}/parameters.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Every provider of the model supports the parameter. */
    public static final String SUPPORT_ALL = "all";
    /** Some providers of the model support the parameter. */
    public static final String SUPPORT_SOME = "some";
    /** No provider of the model supports the parameter. */
    public static final String SUPPORT_NONE = "none";
    /** No provider of the model has a verdict for the parameter; {@link #providers} is empty. */
    public static final String SUPPORT_UNKNOWN = "unknown";

    /** Canonical parameter name (e.g. {@code "temperature"}). */
    @JsonProperty("name")
    public String name;

    /** Human-readable description. */
    @JsonProperty("description")
    public String description;

    /** JSON schema of the accepted value. */
    @JsonProperty("schema")
    public Map<String, Object> schema;

    /** Endpoint to the value Mesh assumes when the request omits the parameter. */
    @JsonProperty("defaults")
    public Map<String, Object> defaults;

    /** Endpoint to the parameter's spelling on that endpoint. */
    @JsonProperty("endpoints")
    public Map<String, Object> endpoints;

    /** One of {@code all}, {@code some}, {@code none}, {@code unknown}. */
    @JsonProperty("support")
    public String support;

    /** Providers that support the parameter. */
    @JsonProperty("providers")
    public List<String> providers;

    /** {@code true} when {@link #support} is {@code all}. */
    public boolean isSupportedByAll() {
        return SUPPORT_ALL.equals(support);
    }

    /** {@code true} when {@link #support} is {@code unknown}. */
    public boolean isSupportUnknown() {
        return SUPPORT_UNKNOWN.equals(support);
    }
}
