package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A suggested action in {@link ParameterError#actions}, discriminated on {@link #type}.
 * <ul>
 *   <li>{@code remove_parameter}: drop {@link #parameter} from the request.</li>
 *   <li>{@code use_provider}: retry on {@link #provider}, which supports the parameter.</li>
 * </ul>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ParameterErrorAction {

    /** Action type: remove the parameter. */
    public static final String TYPE_REMOVE_PARAMETER = "remove_parameter";

    /** Action type: use another provider. */
    public static final String TYPE_USE_PROVIDER = "use_provider";

    /** Action type. */
    @JsonProperty("type")
    public String type;

    /** Parameter to remove; set for {@code remove_parameter}. */
    @JsonProperty("parameter")
    public String parameter;

    /** Provider to use; set for {@code use_provider}. */
    @JsonProperty("provider")
    public String provider;

    /** @return {@code true} if this is a {@code remove_parameter} action */
    public boolean isRemoveParameter() {
        return TYPE_REMOVE_PARAMETER.equals(type);
    }

    /** @return {@code true} if this is a {@code use_provider} action */
    public boolean isUseProvider() {
        return TYPE_USE_PROVIDER.equals(type);
    }
}
