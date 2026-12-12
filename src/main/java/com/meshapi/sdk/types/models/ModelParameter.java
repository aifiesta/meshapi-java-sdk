package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

/** One request parameter in a model's parameter reference. */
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

    /** Parameter name (e.g. {@code "seed"}). */
    public String name;

    /** Human-readable description. */
    public String description;

    /** JSON schema of the parameter's value. */
    public JsonNode schema;

    /** Endpoint to the value Mesh assumes when the request omits the parameter. */
    public Map<String, Object> defaults;

    /** How the parameter is spelled on each endpoint. */
    public JsonNode endpoints;

    /** One of {@code all}, {@code some}, {@code none}, {@code unknown}. */
    public String support;

    /** Providers that support the parameter; empty when {@code support} is {@code unknown}. */
    public List<String> providers;

    /** Returns {@code true} when {@code support} is {@code all}. */
    public boolean isSupportedEverywhere() {
        return SUPPORT_ALL.equals(support);
    }
}
