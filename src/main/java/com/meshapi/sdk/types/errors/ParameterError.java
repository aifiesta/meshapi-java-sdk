package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Describes a request parameter that caused an upstream rejection.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterError {

    /** Reason: the parameter is not supported. */
    public static final String REASON_PARAMETER_NOT_SUPPORTED = "parameter_not_supported";

    /** Reason: the parameter's value is not supported. */
    public static final String REASON_VALUE_NOT_SUPPORTED = "value_not_supported";

    /** The parameter name, in the caller's spelling. */
    @JsonProperty("parameter")
    public String parameter;

    /** Why the parameter was rejected, for example {@code parameter_not_supported}. */
    @JsonProperty("reason")
    public String reason;

    /** Who decided the rejection, for example {@code provider}. */
    @JsonProperty("decided_by")
    public String decidedBy;

    /** How the cause was determined, for example {@code inferred}. */
    @JsonProperty("confidence")
    public String confidence;

    /** Suggested actions to resolve the error. */
    @JsonProperty("actions")
    public List<ParameterErrorAction> actions;
}
