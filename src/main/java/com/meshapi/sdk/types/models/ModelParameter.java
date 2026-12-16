package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * A single request parameter in {@link ModelParameters}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** The parameter name, e.g. {@code temperature}. */
    @JsonProperty("name")
    public String name;

    /**
     * For each supporting provider, the value it applies when the request omits this parameter.
     */
    @JsonProperty("provider_defaults")
    public List<ProviderDefault> providerDefaults;
}
