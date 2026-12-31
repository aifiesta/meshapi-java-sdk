package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Error object returned inside the {@code error} envelope of a failed API response.
 *
 * <p>All fields are optional. A field the server does not send is {@code null}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {

    /** Human-readable error message. */
    @JsonProperty("message")
    public String message;

    /** Error type, for example {@code invalid_request_error}. */
    @JsonProperty("type")
    public String type;

    /** Machine-readable error code. */
    @JsonProperty("code")
    public String code;

    /** Name of the request parameter that caused the error, if any. */
    @JsonProperty("param")
    public String param;

    /**
     * Short reason code explaining why {@link #param} was rejected, if the server provides one.
     */
    @JsonProperty("param_reason")
    public String paramReason;

    /**
     * Values that {@link #param} accepts, when the parameter takes one of a closed set of values.
     * {@code null} when the server does not list them.
     */
    @JsonProperty("accepted_values")
    public List<Object> acceptedValues;

    /** @return the human-readable error message, or {@code null} */
    public String getMessage() {
        return message;
    }

    /** @return the error type, or {@code null} */
    public String getType() {
        return type;
    }

    /** @return the machine-readable error code, or {@code null} */
    public String getCode() {
        return code;
    }

    /** @return the rejected parameter name, or {@code null} */
    public String getParam() {
        return param;
    }

    /** @return the reason the parameter was rejected, or {@code null} */
    public String getParamReason() {
        return paramReason;
    }

    /** @return the values the parameter accepts, or {@code null} */
    public List<Object> getAcceptedValues() {
        return acceptedValues;
    }

    @Override
    public String toString() {
        return "ErrorDetail{"
                + "message='" + message + '\''
                + ", type='" + type + '\''
                + ", code='" + code + '\''
                + ", param='" + param + '\''
                + ", paramReason='" + paramReason + '\''
                + ", acceptedValues=" + acceptedValues
                + '}';
    }
}
