package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code error} object of a MeshAPI error response.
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

    /** The request parameter the error refers to, if any. */
    @JsonProperty("param")
    public String param;

    /**
     * Structured detail when a provider rejected a parameter the request sent.
     * {@code null} when the server does not send it.
     */
    @JsonProperty("parameter_error")
    public ParameterError parameterError;
}
