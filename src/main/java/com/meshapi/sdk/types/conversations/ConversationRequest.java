package com.meshapi.sdk.types.conversations;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Request body for the {@code /v1/conversations} operations that accept one: create, add items,
 * compact and close a turn.
 *
 * <p>Fields are set by name with {@link Builder#put(String, Object)} and sent as top-level JSON
 * properties. Unset fields are omitted.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ConversationRequest {

    private final Map<String, Object> fields;

    private ConversationRequest(Builder builder) {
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

    /** Builder for {@link ConversationRequest}. */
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
        public ConversationRequest build() {
            return new ConversationRequest(this);
        }
    }
}
