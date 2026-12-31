package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A suggested action attached to a {@link ParameterError}.
 *
 * <p>The {@code type} field tells you which action it is:
 * <ul>
 *   <li>{@code remove_parameter}: resend the request without {@link #parameter}.</li>
 *   <li>{@code use_provider}: resend the request pinned to {@link #provider}, which supports the parameter.</li>
 * </ul>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterErrorAction {

    /** Action type for removing the parameter from the request. */
    public static final String TYPE_REMOVE_PARAMETER = "remove_parameter";

    /** Action type for retrying on another provider of the same model. */
    public static final String TYPE_USE_PROVIDER = "use_provider";

    /** Action discriminator, for example {@code remove_parameter} or {@code use_provider}. */
    @JsonProperty("type")
    public String type;

    /** Parameter to remove; set when {@code type} is {@code remove_parameter}. */
    @JsonProperty("parameter")
    public String parameter;

    /** Provider to use; set when {@code type} is {@code use_provider}. */
    @JsonProperty("provider")
    public String provider;

    /** @return true if this action asks you to remove a parameter. */
    public boolean isRemoveParameter() {
        return TYPE_REMOVE_PARAMETER.equals(type);
    }

    /** @return true if this action suggests another provider. */
    public boolean isUseProvider() {
        return TYPE_USE_PROVIDER.equals(type);
    }
}
