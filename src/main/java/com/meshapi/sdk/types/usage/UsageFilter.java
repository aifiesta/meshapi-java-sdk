package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Filter for usage queries.
 *
 * <pre>{@code
 * UsageFilter filter = UsageFilter.builder()
 *     .source("openai-sdk-python")
 *     .build();
 * }</pre>
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsageFilter {

    /** Only include usage whose request source matches this value. */
    @JsonProperty("source")
    private final String source;

    private UsageFilter(Builder builder) {
        this.source = builder.source;
    }

    /** @return the source filter, or {@code null} if unset */
    public String getSource() {
        return source;
    }

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link UsageFilter}. */
    public static final class Builder {
        private String source;

        private Builder() {
        }

        /**
         * Filter by request source.
         *
         * @param source source value, for example {@code unknown}
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /** @return the built filter */
        public UsageFilter build() {
            return new UsageFilter(this);
        }
    }
}
