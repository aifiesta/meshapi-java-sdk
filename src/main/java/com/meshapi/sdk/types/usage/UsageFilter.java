package com.meshapi.sdk.types.usage;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Filter for usage queries. Build with {@link #builder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsageFilter {

    @JsonProperty("model")
    private final String model;

    @JsonProperty("source")
    private final String source;

    private UsageFilter(Builder b) {
        this.model = b.model;
        this.source = b.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getModel() {
        return model;
    }

    /** @since spec v1.0.460 */
    public String getSource() {
        return source;
    }

    public static final class Builder {
        private String model;
        private String source;

        private Builder() {}

        /** Restrict results to one model id. */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * Restrict results to requests with this {@code source}.
         *
         * @since spec v1.0.460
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
