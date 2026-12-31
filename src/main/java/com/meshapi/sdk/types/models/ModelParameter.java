package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * One request parameter of a model, as returned by {@code GET /v1/models/{model_id}/parameters}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameter {

    /** Parameter name as sent in a request (e.g. {@code "temperature"}). */
    @JsonProperty("name")
    public String name;

    /** For each supporting provider, the value it applies when the request omits the parameter. */
    @JsonProperty("provider_defaults")
    public List<ProviderDefault> providerDefaults;
}
