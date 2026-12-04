package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A suggested next step inside a {@link ParameterError}.
 *
 * <p>The {@code type} field tells you which variant this is:
 * <ul>
 *   <li>{@code remove_parameter}: resend the request without {@link #parameter}.</li>
 *   <li>{@code use_provider}: resend the request pinned to {@link #provider}, which supports the parameter.</li>
 * </ul>
 * Unknown action types are kept as-is so newer server responses still deserialize.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterErrorAction {

    /** Action type for removing the parameter from the request. */
    public static final String TYPE_REMOVE_PARAMETER = "remove_parameter";

    /** Action type for routing the request to another provider. */
    public static final String TYPE_USE_PROVIDER = "use_provider";

    /** The action discriminator, for example {@code remove_parameter} or {@code use_provider}. */
    @JsonProperty("type")
    public String type;

    /** The parameter to remove. Set when {@code type} is {@code remove_parameter}. */
    @JsonProperty("parameter")
    public String parameter;

    /** The provider to use instead. Set when {@code type} is {@code use_provider}. */
    @JsonProperty("provider")
    public String provider;

    /** @return {@code true} when this action asks you to drop a parameter. */
    public boolean isRemoveParameter() {
        return TYPE_REMOVE_PARAMETER.equals(type);
    }

    /** @return {@code true} when this action suggests another provider. */
    public boolean isUseProvider() {
        return TYPE_USE_PROVIDER.equals(type);
    }
}
