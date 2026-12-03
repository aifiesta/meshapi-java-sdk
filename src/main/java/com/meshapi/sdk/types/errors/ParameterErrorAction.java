package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A suggested next step inside a {@link ParameterError}.
 *
 * <p>The {@link #type} field tells which fields are set:
 * <ul>
 *   <li>{@code remove_parameter}: {@link #parameter} names the parameter to drop from the request.</li>
 *   <li>{@code use_provider}: {@link #provider} names another provider of the same model that
 *       supports the parameter.</li>
 * </ul>
 * Unknown action types are kept as-is so newer server responses still deserialise.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterErrorAction {

    /** Action type for removing the parameter from the request. */
    public static final String TYPE_REMOVE_PARAMETER = "remove_parameter";

    /** Action type for retrying on a different provider. */
    public static final String TYPE_USE_PROVIDER = "use_provider";

    /** Action discriminator, for example {@code remove_parameter} or {@code use_provider}. */
    @JsonProperty("type")
    public String type;

    /** Parameter to remove. Set when {@link #type} is {@code remove_parameter}. */
    @JsonProperty("parameter")
    public String parameter;

    /** Provider to retry on. Set when {@link #type} is {@code use_provider}. */
    @JsonProperty("provider")
    public String provider;

    /** @return {@code true} if this action asks the caller to remove a parameter. */
    public boolean isRemoveParameter() {
        return TYPE_REMOVE_PARAMETER.equals(type);
    }

    /** @return {@code true} if this action suggests retrying on another provider. */
    public boolean isUseProvider() {
        return TYPE_USE_PROVIDER.equals(type);
    }
}
