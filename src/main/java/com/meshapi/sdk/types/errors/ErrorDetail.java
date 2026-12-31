package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The {@code error} object of a MeshAPI error response body.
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

    /** Name of the request parameter the error relates to, when known. */
    @JsonProperty("param")
    public String param;

    /**
     * Details of the parameter an upstream provider rejected.
     *
     * <p>Optional: {@code null} when the rejected parameter cannot be named.
     */
    @JsonProperty("parameter_error")
    public ParameterError parameterError;

    /** @return {@code true} when {@link #parameterError} is present. */
    public boolean hasParameterError() {
        return parameterError != null;
    }
}
