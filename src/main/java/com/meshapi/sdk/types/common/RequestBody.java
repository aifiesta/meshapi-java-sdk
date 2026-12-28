package com.meshapi.sdk.types.common;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A JSON request body built field by field.
 *
 * <p>Used for the conversation and memory binding endpoints. Null values are left out.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class RequestBody {

    private final Map<String, Object> fields;

    private RequestBody(Builder builder) {
        this.fields = Collections.unmodifiableMap(new LinkedHashMap<>(builder.fields));
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the fields of this body */
    @JsonAnyGetter
    public Map<String, Object> fields() {
        return fields;
    }

    /** Builder for {@link RequestBody}. */
    public static final class Builder {
        private final Map<String, Object> fields = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * Sets a field. A null value removes it.
         *
         * @param name  field name
         * @param value field value
         * @return this builder
         */
        public Builder field(String name, Object value) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("name must not be null or blank");
            }
            if (value == null) {
                fields.remove(name);
            } else {
                fields.put(name, value);
            }
            return this;
        }

        /** @return the body */
        public RequestBody build() {
            return new RequestBody(this);
        }
    }
}
