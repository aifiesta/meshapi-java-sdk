package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}: every parameter of a model's surface.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameters {

    /** The model ID the parameters belong to. */
    @JsonProperty("model_id")
    public String modelId;

    /** Whether the parameter matrix is published; {@code false} while publishing is not enabled. */
    @JsonProperty("published")
    public Boolean published;

    /** One entry per parameter. */
    @JsonProperty("parameters")
    public List<Parameter> parameters;

    /** A single parameter of the model. */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Parameter {

        /** Parameter name (e.g. {@code "temperature"}). */
        @JsonProperty("name")
        public String name;

        /** Human-readable description. */
        @JsonProperty("description")
        public String description;

        /** JSON schema of the accepted value. */
        @JsonProperty("schema")
        public Map<String, Object> schema;

        /** Endpoint to the value assumed when the request omits the parameter. */
        @JsonProperty("defaults")
        public Map<String, Object> defaults;

        /** Endpoint to the parameter's spelling on that endpoint. */
        @JsonProperty("endpoints")
        public Map<String, Object> endpoints;

        /** {@code all}, {@code some}, {@code none}, or {@code unknown}. */
        @JsonProperty("support")
        public String support;

        /** Providers of the model that support the parameter; empty when {@code support} is {@code unknown}. */
        @JsonProperty("providers")
        public List<String> providers;

        /** Returns {@code true} when every provider of the model supports the parameter. */
        public boolean isSupportedByAll() {
            return "all".equals(support);
        }
    }
}
