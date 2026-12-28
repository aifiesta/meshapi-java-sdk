package com.meshapi.sdk.types.conversations;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A stored conversation returned by the {@code /v1/conversations} endpoints.
 *
 * <p>Fields other than {@code id} are kept in {@link #getAdditionalProperties()}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Conversation {

    /** The conversation id. */
    public String id;

    private final Map<String, Object> additionalProperties = new LinkedHashMap<>();

    /** Returns every response field not mapped to a typed field. */
    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        additionalProperties.put(name, value);
    }
}
