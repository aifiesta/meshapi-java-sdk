package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Structured detail returned when an upstream provider rejects a parameter the request sent.
 *
 * <p>Present on {@link ErrorDetail#parameterError} only when the cause can be named; it is
 * {@code null} otherwise.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterError {

    /** The parameter that was rejected, spelled as the caller sent it. */
    @JsonProperty("parameter")
    public String parameter;

    /** Why it was rejected, for example {@code parameter_not_supported} or {@code value_not_supported}. */
    @JsonProperty("reason")
    public String reason;

    /** Who decided the rejection, for example {@code provider}. */
    @JsonProperty("decided_by")
    public String decidedBy;

    /** How certain the cause is, for example {@code inferred}. */
    @JsonProperty("confidence")
    public String confidence;

    /** Suggested fixes, in order. May be empty or {@code null}. */
    @JsonProperty("actions")
    public List<ParameterErrorAction> actions;
}
