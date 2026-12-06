package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * The {@code error} object of an API error response.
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

    /** Name of the offending request parameter, when known. */
    @JsonProperty("param")
    public String param;

    /** Additional error details. */
    @JsonProperty("details")
    public JsonNode details;

    /**
     * Details about a request parameter the selected model or provider does not support.
     *
     * <p>Present only on parameter errors; {@code null} otherwise. Kept as raw JSON so new
     * keys are readable without an SDK update.</p>
     */
    @JsonProperty("parameter_error")
    public JsonNode parameterError;

    /**
     * Returns whether this error carries a {@link #parameterError} object.
     *
     * @return {@code true} if {@code parameter_error} is present and not null
     */
    public boolean isParameterError() {
        return parameterError != null && !parameterError.isNull();
    }
}
