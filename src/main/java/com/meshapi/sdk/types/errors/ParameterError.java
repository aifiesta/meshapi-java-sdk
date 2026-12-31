package com.meshapi.sdk.types.errors;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Details about a request parameter the API or the upstream provider refused.
 *
 * <p>Returned as {@code parameter_error} inside an error body's detail. The same
 * information is recorded on usage events as {@code error_param} and
 * {@code error_param_reason}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ParameterError {

    /** The parameter name as the caller spelled it, if present. */
    public String param;

    /** Why the parameter was refused, for example {@code value_not_supported}. */
    public String reason;

    private final Map<String, Object> extra = new LinkedHashMap<>();

    @JsonAnySetter
    void setExtra(String key, Object value) {
        extra.put(key, value);
    }

    /** @return any fields not mapped to a typed property */
    public Map<String, Object> getExtra() {
        return Collections.unmodifiableMap(extra);
    }
}
