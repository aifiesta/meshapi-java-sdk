package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code error} object in a MeshAPI error response body.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {

    /** Human-readable error message. */
    @JsonProperty("message")
    public String message;

    /** Error type. */
    @JsonProperty("type")
    public String type;

    /** Machine-readable error code. */
    @JsonProperty("code")
    public String code;

    /** Name of the request parameter the error refers to, when known. */
    @JsonProperty("param")
    public String param;

    /**
     * Structured detail on a rejected parameter, or {@code null} when the cause cannot be named.
     */
    @JsonProperty("parameter_error")
    public ParameterError parameterError;
}
