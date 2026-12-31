package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * The {@code error} object of an API error response.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {

    /** Machine-readable error code. */
    @JsonProperty("code")
    public String code;

    /** Human-readable error message. */
    @JsonProperty("message")
    public String message;

    /**
     * Details about a rejected request parameter, when the error was caused by one.
     * Kept as raw JSON; {@code null} when absent.
     */
    @JsonProperty("parameter_error")
    public JsonNode parameterError;
}
