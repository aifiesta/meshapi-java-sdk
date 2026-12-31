package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A usage event returned by {@code /v1/usage/events} and {@code /v1/usage/requests/{id}}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageEventOut {

    /** Event id. */
    @JsonProperty("id")
    public String id;

    /** Model requested. */
    @JsonProperty("model")
    public String model;

    /**
     * The request parameter named in the error, as the caller spelled it,
     * or {@code null} when the error carried no parameter error.
     */
    @JsonProperty("error_param")
    public String errorParam;

    /** Why the parameter in {@link #errorParam} was refused, or {@code null}. */
    @JsonProperty("error_param_reason")
    public String errorParamReason;

    /** What made the request (for example an SDK signature or a key label); {@code unknown} when not derived. */
    @JsonProperty("source")
    public String source;

    public String getErrorParam() {
        return errorParam;
    }

    public String getErrorParamReason() {
        return errorParamReason;
    }

    public String getSource() {
        return source;
    }
}
