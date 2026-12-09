package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Error detail returned in a MeshAPI error body.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {

    /** Machine-readable error code. */
    @JsonProperty("code")
    public String code;

    /** Human-readable error message. */
    @JsonProperty("message")
    public String message;

    /** Error type. */
    @JsonProperty("type")
    public String type;

    /**
     * Details about the request parameter that caused the error, or {@code null}
     * when the error is not tied to a single parameter.
     */
    @JsonProperty("parameter_error")
    public JsonNode parameterError;

    /** Returns the parameter error block, or {@code null} when absent. */
    public JsonNode getParameterError() {
        return parameterError;
    }
}
