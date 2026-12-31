package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A usage event returned by {@code GET /v1/usage/events} and
 * {@code GET /v1/usage/requests/{id}}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageEventOut {

    /** Event id. */
    @JsonProperty("id")
    public String id;

    /** Model used for the request. */
    @JsonProperty("model")
    public String model;

    /**
     * Name of the request parameter that caused the error, as the caller
     * spelled it. {@code null} unless the error carried a parameter error.
     *
     * @since spec v1.0.460
     */
    @JsonProperty("error_param")
    public String errorParam;

    /**
     * Why the parameter in {@link #errorParam} was refused. {@code null}
     * unless the error carried a parameter error.
     *
     * @since spec v1.0.460
     */
    @JsonProperty("error_param_reason")
    public String errorParamReason;

    /**
     * What made the request, for example an SDK signature or a key label.
     * Reads {@code unknown} when it could not be determined.
     *
     * @since spec v1.0.460
     */
    @JsonProperty("source")
    public String source;
}
