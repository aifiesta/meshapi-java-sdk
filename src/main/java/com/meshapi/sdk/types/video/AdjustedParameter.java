package com.meshapi.sdk.types.video;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A request parameter that the gateway served with a different value than the one requested.
 *
 * <p>Returned in the {@code adjusted_parameters} list of a video submit response. For example, a
 * model that does not offer the requested resolution tier may be served at another tier:
 *
 * <pre>{@code
 * {"name": "resolution", "requested": "360p", "served": "720p"}
 * }</pre>
 *
 * <p>Only a named tier that differs from the one requested is reported, so aliases and exact sizes
 * are not listed. The price follows the served value.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class AdjustedParameter {

    /** Name of the adjusted parameter, for example {@code resolution}. */
    @JsonProperty("name")
    public String name;

    /** Value sent in the request. */
    @JsonProperty("requested")
    public String requested;

    /** Value the job is actually served with. */
    @JsonProperty("served")
    public String served;

    /** Creates an empty instance (used by Jackson). */
    public AdjustedParameter() {
    }

    /**
     * Creates an instance with all fields set.
     *
     * @param name      name of the adjusted parameter
     * @param requested value sent in the request
     * @param served    value the job is served with
     */
    public AdjustedParameter(String name, String requested, String served) {
        this.name = name;
        this.requested = requested;
        this.served = served;
    }

    @Override
    public String toString() {
        return "AdjustedParameter{name='" + name + "', requested='" + requested
                + "', served='" + served + "'}";
    }
}
