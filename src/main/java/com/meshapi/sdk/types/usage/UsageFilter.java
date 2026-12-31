package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Filter for usage queries.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsageFilter {

    /** Model id to filter by. */
    @JsonProperty("model")
    public String model;

    /** Request source to filter by, for example {@code openai-sdk-python}. */
    @JsonProperty("source")
    public String source;

    public UsageFilter() {
    }

    private UsageFilter(Builder b) {
        this.model = b.model;
        this.source = b.source;
    }

    /** @return a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link UsageFilter}. */
    public static final class Builder {
        private String model;
        private String source;

        /** Filter by model id. */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /** Filter by request source. */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public UsageFilter build() {
            return new UsageFilter(this);
        }
    }
}
