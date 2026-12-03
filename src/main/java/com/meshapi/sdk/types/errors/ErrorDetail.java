package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code error} object in a MeshAPI error response body.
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

    /** Name of the request parameter the error relates to, if any. */
    @JsonProperty("param")
    public String param;

    /**
     * Details about a request parameter the provider rejected, with suggested actions.
     * {@code null} when the error does not name a parameter.
     */
    @JsonProperty("parameter_error")
    public ParameterError parameterError;
}
