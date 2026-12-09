package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Filter for usage queries.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsageFilter {

    /** Only return usage from this request source. */
    @JsonProperty("source")
    private final String source;

    private UsageFilter(Builder b) {
        this.source = b.source;
    }

    public String getSource() {
        return source;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link UsageFilter}. */
    public static final class Builder {
        private String source;

        /** Filters by request source, for example {@code openai-sdk-python}. */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public UsageFilter build() {
            return new UsageFilter(this);
        }
    }
}
