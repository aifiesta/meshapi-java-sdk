package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Error detail returned by the MeshAPI gateway in an error envelope.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {

    /**
     * Structured detail about a request parameter that caused the error, or {@code null}
     * when the error is not tied to a parameter.
     *
     * @since spec v1.0.457
     */
    @JsonProperty("parameter_error")
    public JsonNode parameterError;

    /**
     * Returns {@code true} when the gateway attached parameter error detail.
     *
     * @return whether {@link #parameterError} is present and not JSON null
     */
    public boolean hasParameterError() {
        return parameterError != null && !parameterError.isNull();
    }
}
