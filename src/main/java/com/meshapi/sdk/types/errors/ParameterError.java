package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Details about a request parameter the upstream provider rejected.
 *
 * <p>Present on {@link ErrorDetail#parameterError} when the provider's error names a
 * parameter the request sent. May be absent.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterError {

    /** The rejected parameter, spelled as the caller sent it. */
    @JsonProperty("parameter")
    public String parameter;

    /** Why it was rejected: {@code parameter_not_supported} or {@code value_not_supported}. */
    @JsonProperty("reason")
    public String reason;

    /** Who decided the rejection, for example {@code provider}. */
    @JsonProperty("decided_by")
    public String decidedBy;

    /** How certain the attribution is, for example {@code inferred}. */
    @JsonProperty("confidence")
    public String confidence;

    /** Suggested next steps; may be empty or null. */
    @JsonProperty("actions")
    public List<ParameterErrorAction> actions;
}
