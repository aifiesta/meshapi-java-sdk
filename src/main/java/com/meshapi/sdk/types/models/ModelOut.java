package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A model entry returned by {@code GET /v1/models}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelOut {

    /** Model id, for example {@code openai/gpt-4o-mini}. */
    @JsonProperty("id")
    public String id;

    /** Object type, usually {@code model}. */
    @JsonProperty("object")
    public String object;

    /** Creation time as a Unix timestamp in seconds. */
    @JsonProperty("created")
    public Long created;

    /** Owner of the model. */
    @JsonProperty("owned_by")
    public String ownedBy;

    /** Display name of the model. */
    @JsonProperty("name")
    public String name;

    /**
     * Request parameters every provider of this model supports.
     *
     * <p>{@code null} when the list is not published for this model, or while any provider's
     * list is incomplete. A listed field means the field is forwarded upstream; it does not
     * mean every value is honoured.</p>
     */
    @JsonProperty("supported_parameters")
    public List<String> supportedParameters;

    /**
     * Returns whether the given parameter is listed in {@link #supportedParameters}.
     *
     * @param parameter the request field name, for example {@code temperature}
     * @return {@code true} if listed, {@code false} if not listed or the list is unknown
     */
    public boolean supportsParameter(String parameter) {
        return supportedParameters != null && supportedParameters.contains(parameter);
    }
}
