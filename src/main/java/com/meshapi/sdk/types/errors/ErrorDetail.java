package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

/**
 * Error body returned by the MeshAPI gateway inside an error envelope.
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

    /** Request parameter the error relates to, if any. */
    @JsonProperty("param")
    public String param;

    /**
     * Details about a request parameter the upstream provider refused.
     * Present only when the error was caused by a specific parameter;
     * {@code null} otherwise.
     *
     * @since spec v1.0.460
     */
    @JsonProperty("parameter_error")
    public Map<String, Object> parameterError;

    /** @return {@code true} if this error carries a {@code parameter_error} block. */
    public boolean hasParameterError() {
        return parameterError != null;
    }
}
