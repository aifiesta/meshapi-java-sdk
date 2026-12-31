package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

/**
 * One request parameter of a model, as returned by {@code GET /v1/models/{model_id}/parameters}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    public static final String SUPPORT_ALL = "all";
    public static final String SUPPORT_SOME = "some";
    public static final String SUPPORT_NONE = "none";
    public static final String SUPPORT_UNKNOWN = "unknown";

    /** Parameter name (e.g. {@code "seed"}). */
    @JsonProperty("name")
    public String name;

    /** Human-readable description. */
    @JsonProperty("description")
    public String description;

    /** JSON schema of the accepted value. */
    @JsonProperty("schema")
    public JsonNode schema;

    /** Endpoint to the value assumed when the request omits the parameter. */
    @JsonProperty("defaults")
    public Map<String, JsonNode> defaults;

    /** How the parameter is spelled on each endpoint. */
    @JsonProperty("endpoints")
    public JsonNode endpoints;

    /** {@code all}, {@code some}, {@code none} or {@code unknown}. */
    @JsonProperty("support")
    public String support;

    /** Providers that support the parameter; empty when {@code support} is {@code unknown}. */
    @JsonProperty("providers")
    public List<String> providers;

    /** Returns {@code true} when every provider of the model supports this parameter. */
    public boolean isSupportedByAll() {
        return SUPPORT_ALL.equals(support);
    }
}
