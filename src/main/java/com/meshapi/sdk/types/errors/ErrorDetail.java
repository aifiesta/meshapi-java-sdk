package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Error detail returned in a MeshAPI error response body.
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

    /**
     * Details about the request parameter that caused the error, when the error
     * was caused by a specific parameter. {@code null} otherwise.
     *
     * <p>Kept as a raw JSON node so that new keys in the block are preserved.</p>
     */
    @JsonProperty("parameter_error")
    public JsonNode parameterError;

    /** @return {@code true} when the error body carries a {@code parameter_error} block. */
    public boolean hasParameterError() {
        return parameterError != null && !parameterError.isNull();
    }
}
