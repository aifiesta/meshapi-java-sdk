package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Filter for usage queries.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsageFilter {

    @JsonProperty("source")
    private final String source;

    private UsageFilter(Builder b) {
        this.source = b.source;
    }

    /** @return the request source to filter on, or {@code null}. */
    public String getSource() {
        return source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String source;

        /**
         * Only include usage whose request source matches this value.
         *
         * @param source a source label such as {@code openai-sdk-python} or {@code unknown}
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public UsageFilter build() {
            return new UsageFilter(this);
        }
    }
}
