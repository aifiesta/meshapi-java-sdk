package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Describes the request parameter an upstream provider rejected.
 *
 * <p>Present on {@link ErrorDetail#parameterError} only when the rejected parameter can be
 * named; otherwise the field is {@code null}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterError {

    /** Reason value when the provider does not support the parameter at all. */
    public static final String REASON_PARAMETER_NOT_SUPPORTED = "parameter_not_supported";

    /** Reason value when the provider does not support the value sent for the parameter. */
    public static final String REASON_VALUE_NOT_SUPPORTED = "value_not_supported";

    /** The parameter name, in the spelling the request used. */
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

    /** Suggested action, for example one that removes the parameter; kept as raw JSON. */
    @JsonProperty("action")
    public JsonNode action;

    /** @return {@code true} when the provider does not support the parameter. */
    public boolean isParameterNotSupported() {
        return REASON_PARAMETER_NOT_SUPPORTED.equals(reason);
    }

    /** @return {@code true} when the provider does not support the value sent. */
    public boolean isValueNotSupported() {
        return REASON_VALUE_NOT_SUPPORTED.equals(reason);
    }
}
