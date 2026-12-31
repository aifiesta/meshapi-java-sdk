package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

/** One request parameter of a model, as listed by {@code GET /v1/models/{model_id}/parameters}. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Parameter name (e.g. {@code "seed"}). */
    @JsonProperty("name")
    public String name;

    /** Human-readable description. */
    @JsonProperty("description")
    public String description;

    /** JSON Schema of the accepted value. */
    @JsonProperty("schema")
    public JsonNode schema;

    /** Endpoint to the value assumed when a request omits the parameter. */
    @JsonProperty("defaults")
    public Map<String, Object> defaults;

    /** Endpoint to the spelling of the parameter on that endpoint. */
    @JsonProperty("endpoints")
    public JsonNode endpoints;

    /** Support verdict: {@code all}, {@code some}, {@code none} or {@code unknown}. */
    @JsonProperty("support")
    public String support;

    /** Providers that support the parameter. Empty when {@code support} is {@code unknown}. */
    @JsonProperty("providers")
    public List<String> providers;
}
