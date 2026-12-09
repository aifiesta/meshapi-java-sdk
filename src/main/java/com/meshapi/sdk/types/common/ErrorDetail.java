package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Error detail returned in a MeshAPI error envelope.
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
     * Details about a request parameter that caused the error, when the error is
     * tied to a specific parameter. {@code null} when not present.
     */
    @JsonProperty("parameter_error")
    public JsonNode parameterError;
}
