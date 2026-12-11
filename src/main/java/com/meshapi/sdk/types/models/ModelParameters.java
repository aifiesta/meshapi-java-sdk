package com.meshapi.sdk.types.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * Response of GET /v1/models/{model_id}/parameters.
 *
 * <p>Lists every parameter of the model's surface. Unknown fields are ignored so new
 * server fields do not break older clients.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModelParameters {

    /** The model ID the parameters belong to. */
    @JsonProperty("model_id")
    public String modelId;

    /** {@code false} while the parameter matrix is not yet published for this deployment. */
    @JsonProperty("published")
    public Boolean published;

    /** One entry per parameter. */
    @JsonProperty("parameters")
    public List<ModelParameter> parameters;

    /** Returns the parameter with the given name, or {@code null} if absent. */
    public ModelParameter find(String name) {
        if (parameters == null || name == null) return null;
        for (ModelParameter p : parameters) {
            if (name.equals(p.name)) return p;
        }
        return null;
    }

    /** Returns the names of parameters every provider of the model supports. */
    public List<String> supportedByAll() {
        List<String> out = new ArrayList<>();
        if (parameters == null) return out;
        for (ModelParameter p : parameters) {
            if (p.isSupportedByAll()) out.add(p.name);
        }
        return out;
    }
}
