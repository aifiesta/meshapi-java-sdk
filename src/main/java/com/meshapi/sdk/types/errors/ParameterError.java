package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Structured detail about a request parameter that an upstream provider rejected.
 *
 * <p>Returned as {@code error.parameter_error} when the provider's error names a parameter the
 * request sent. The field is optional and may be absent on any error.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterError {

    /** Reason value when the parameter itself is not supported. */
    public static final String REASON_PARAMETER_NOT_SUPPORTED = "parameter_not_supported";

    /** Reason value when the parameter is supported but the sent value is not. */
    public static final String REASON_VALUE_NOT_SUPPORTED = "value_not_supported";

    /** The parameter name, in the spelling the caller used. */
    @JsonProperty("parameter")
    public String parameter;

    /** Why it was rejected: {@code parameter_not_supported} or {@code value_not_supported}. */
    @JsonProperty("reason")
    public String reason;

    /** Who decided the rejection, for example {@code provider}. */
    @JsonProperty("decided_by")
    public String decidedBy;

    /** How the cause was determined, for example {@code inferred}. */
    @JsonProperty("confidence")
    public String confidence;

    /** Suggested next steps. May be empty. */
    @JsonProperty("actions")
    public List<ParameterErrorAction> actions;
}
