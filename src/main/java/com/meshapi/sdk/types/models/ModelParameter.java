package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

/**
 * One parameter entry returned by {@code GET /v1/models/{model_id}/parameters}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Parameter name (e.g. {@code "temperature"}). */
    public String name;

    /** Human-readable description. */
    public String description;

    /** JSON schema of the accepted value. */
    public JsonNode schema;

    /** Maps an endpoint to the value assumed when the request omits the parameter. */
    public Map<String, Object> defaults;

    /** Maps an endpoint to the parameter's spelling on that endpoint. */
    public Map<String, String> spellings;

    /** {@code all}, {@code some}, {@code none} or {@code unknown}. */
    public String support;

    /** Providers that support the parameter; empty when {@code support} is {@code unknown}. */
    public List<String> providers;
}
