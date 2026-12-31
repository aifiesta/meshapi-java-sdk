package com.meshapi.sdk.types.memories;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Request body for {@code POST /v1/memories/bindings}, {@code POST /v1/memories/bindings/preview}
 * and {@code POST /v1/memories/{slug_or_id}/copy-to-org}.
 *
 * <p>Fields are set by name with {@link Builder#put(String, Object)} and sent as top-level JSON
 * properties. Unset fields are omitted.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class MemoryBindingRequest {

    private final Map<String, Object> fields;

    private MemoryBindingRequest(Builder builder) {
        this.fields = Collections.unmodifiableMap(new LinkedHashMap<>(builder.fields));
    }

    /** Returns a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** Returns the fields that are sent, in insertion order. */
    @JsonAnyGetter
    public Map<String, Object> fields() {
        return fields;
    }

    /** Builder for {@link MemoryBindingRequest}. */
    public static final class Builder {
        private final Map<String, Object> fields = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * Sets a body field. A {@code null} value removes the field.
         *
         * @param name  JSON property name
         * @param value JSON-serialisable value
         * @return this builder
         */
        public Builder put(String name, Object value) {
            Objects.requireNonNull(name, "name must not be null");
            if (value == null) {
                fields.remove(name);
            } else {
                fields.put(name, value);
            }
            return this;
        }

        /** Builds the request. */
        public MemoryBindingRequest build() {
            return new MemoryBindingRequest(this);
        }
    }
}
