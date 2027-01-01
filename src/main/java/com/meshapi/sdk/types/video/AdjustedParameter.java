package com.meshapi.sdk.types.video;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A request parameter that the gateway served at a different value than the one requested.
 *
 * <p>Returned in {@link VideoSubmitResponse#adjustedParameters}. For example, a request for
 * {@code resolution=360p} on a model that only renders 720p is reported with
 * {@code name="resolution"}, {@code requested="360p"} and {@code served="720p"}.
 * Only a named tier that differs is reported; aliases and exact sizes are not.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AdjustedParameter {

    /** Name of the adjusted parameter, for example {@code resolution}. */
    @JsonProperty("name")
    public String name;

    /** Value sent in the request. */
    @JsonProperty("requested")
    public String requested;

    /** Value the job is served at. */
    @JsonProperty("served")
    public String served;

    @Override
    public String toString() {
        return "AdjustedParameter{name='" + name + "', requested='" + requested + "', served='" + served + "'}";
    }
}
