package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A usage event returned by {@code GET /v1/usage/events} and
 * {@code GET /v1/usage/requests/{id}}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageEventOut {

    /**
     * The request parameter that caused the error, spelled as the caller sent it.
     * Set only when the error response carried a {@code parameter_error} block.
     */
    @JsonProperty("error_param")
    public String errorParam;

    /**
     * Why the parameter in {@link #errorParam} was refused. Set only when the
     * error response carried a {@code parameter_error} block.
     */
    @JsonProperty("error_param_reason")
    public String errorParamReason;

    /**
     * What made the request, for example an SDK signature or the API key's
     * default source label. {@code unknown} when it could not be determined.
     */
    @JsonProperty("source")
    public String source;
}
