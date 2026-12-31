package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Structured detail attached to a MeshAPI error response.
 *
 * <p>Unknown fields are ignored, so newer server fields never break deserialisation.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorDetail {

    /**
     * Values the server accepts for the parameter that caused the error, when it reports them.
     * {@code null} when the server does not send the field.
     */
    @JsonProperty("accepted_values")
    public List<String> acceptedValues;

    /**
     * Why the server refused the parameter that caused the error, when it reports a reason.
     * {@code null} when the server does not send the field.
     */
    @JsonProperty("param_reason")
    public String paramReason;

    /** Creates an empty detail; used by Jackson. */
    public ErrorDetail() {
    }

    /**
     * Returns the accepted values for the offending parameter.
     *
     * @return the accepted values, or {@code null} if not reported
     */
    public List<String> getAcceptedValues() {
        return acceptedValues;
    }

    /**
     * Returns the reason the offending parameter was refused.
     *
     * @return the reason, or {@code null} if not reported
     */
    public String getParamReason() {
        return paramReason;
    }
}
