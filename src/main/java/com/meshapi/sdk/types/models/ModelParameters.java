package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * Response of {@code GET /v1/models/{model_id}/parameters}: every request parameter of the
 * model's surface.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameters {

    /** The model ID the reference describes. */
    @JsonProperty("model_id")
    public String modelId;

    /** Whether the reference is published; {@code false} while publishing is turned off. */
    public Boolean published;

    /** One entry per parameter. */
    public List<ModelParameter> parameters;

    /** Returns the entry for {@code name} (case-insensitive), or {@code null} if absent. */
    public ModelParameter find(String name) {
        if (parameters == null || name == null) return null;
        for (ModelParameter p : parameters) {
            if (p.name != null && p.name.equalsIgnoreCase(name)) return p;
        }
        return null;
    }

    /** Returns the names whose {@code support} is {@code all}. */
    public List<String> supportedEverywhere() {
        List<String> out = new ArrayList<>();
        if (parameters == null) return out;
        for (ModelParameter p : parameters) {
            if (p.isSupportedEverywhere()) out.add(p.name);
        }
        return out;
    }
}
