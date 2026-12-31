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

    /** @return a new builder */
    public static Builder builder() {
        return new Builder();
    }

    /** @return the model filter, or {@code null} */
    public String getModel() {
        return model;
    }

    /**
     * @return the request source filter, or {@code null}
     * @since spec v1.0.457
     */
    public String getSource() {
        return source;
    }

    /** Builder for {@link UsageFilter}. */
    public static final class Builder {
        private String model;
        private String source;

        private Builder() {
        }

        /**
         * Restricts results to one model id.
         *
         * @param model model id
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * Restricts results to usage rows with the given request source.
         *
         * @param source source value, for example {@code unknown}
         * @return this builder
         * @since spec v1.0.457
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
