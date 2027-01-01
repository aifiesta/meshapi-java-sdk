package com.meshapi.sdk.types.video;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Response returned when a video generation job is submitted.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VideoSubmitResponse {

    /**
     * Parameters the job is served at a different value than requested, or {@code null} when
     * nothing was adjusted. Pricing follows the served value.
     *
     * <p>Only the submit response carries this field; polling responses do not.
     */
    @JsonProperty("adjusted_parameters")
    public List<AdjustedParameter> adjustedParameters;

    /**
     * Returns {@code true} when the gateway reported at least one adjusted parameter.
     *
     * @return whether {@link #adjustedParameters} is non-empty
     */
    public boolean hasAdjustedParameters() {
        return adjustedParameters != null && !adjustedParameters.isEmpty();
    }
}
